import 'dart:async';
import 'dart:io';

import 'package:material_ui/material_ui.dart';
import 'package:flutter/services.dart';
import 'robot_protocol.dart';

void main() => runApp(const HexRobotApp());

class HexRobotApp extends StatelessWidget {
  const HexRobotApp({super.key});

  @override
  Widget build(BuildContext context) => MaterialApp(
        title: 'HexRobot',
        debugShowCheckedModeBanner: false,
        theme: ThemeData(
          brightness: Brightness.dark,
          scaffoldBackgroundColor: const Color(0xFF0B1018),
          colorScheme: ColorScheme.fromSeed(
            seedColor: const Color(0xFFFF8A35),
            brightness: Brightness.dark,
          ),
          useMaterial3: true,
        ),
        home: const RobotHomePage(),
      );
}

class RobotHomePage extends StatefulWidget {
  const RobotHomePage({super.key});

  @override
  State<RobotHomePage> createState() => _RobotHomePageState();
}

class _RobotHomePageState extends State<RobotHomePage>
    with WidgetsBindingObserver {
  static const _wifiChannel = MethodChannel('hexrobot/wifi');
  static const _ssid = 'Adeept_ADA033';
  static const _password = '12345678';
  static const _host = '192.168.4.1';
  static const _port = 4000;

  Socket? _socket;
  bool _connecting = false;
  bool _manualWifiReady = false;
  bool _automatic = false;
  bool _keepDistance = false;
  bool _steady = false;
  bool _music = false;
  String _status = 'Не подключено';
  String? _error;
  String _lightEffect = 'breath';
  Color _lightColor = const Color(0xFF28C7FA);

  bool get _isConnected => _socket != null;

  @override
  void initState() {
    super.initState();
    WidgetsBinding.instance.addObserver(this);
  }

  @override
  void didChangeAppLifecycleState(AppLifecycleState state) {
    if (state == AppLifecycleState.inactive ||
        state == AppLifecycleState.paused) {
      _send(RobotProtocol.stop);
      _send(RobotProtocol.lookStop);
    }
  }

  @override
  void dispose() {
    WidgetsBinding.instance.removeObserver(this);
    _socket?.destroy();
    super.dispose();
  }

  Future<void> _connect() async {
    if (_connecting || _isConnected) return;
    setState(() {
      _connecting = true;
      _error = null;
      _status = 'Подключение…';
    });

    try {
      if (!_manualWifiReady) {
        final wifiReady = await _wifiChannel.invokeMethod<bool>(
          'connectWifi',
          {'ssid': _ssid, 'password': _password},
        );
        if (wifiReady != true) {
          _manualWifiReady = true;
          setState(() {
            _status = 'Подключите Wi‑Fi $_ssid и нажмите ещё раз';
            _connecting = false;
          });
          return;
        }
      }

      final socket = await Socket.connect(
        _host,
        _port,
        timeout: const Duration(seconds: 8),
      );
      socket.setOption(SocketOption.tcpNoDelay, true);
      _socket = socket;
      socket.listen(
        (_) {},
        onDone: () {
          if (identical(_socket, socket)) {
            _connectionEnded('Соединение с роботом потеряно');
          }
        },
        onError: (Object error) {
          if (identical(_socket, socket)) {
            _connectionEnded('Ошибка соединения: $error');
          }
        },
        cancelOnError: true,
      );
      if (mounted) {
        setState(() {
          _status = 'Подключено к ADA033';
          _connecting = false;
          _error = null;
        });
      }
    } on PlatformException catch (error) {
      _setConnectionError(error.message ?? 'Не удалось подключиться к Wi‑Fi');
    } on SocketException catch (error) {
      _setConnectionError(
        'Нет связи с роботом. Проверьте Wi‑Fi $_ssid. ${error.message}',
      );
    } on TimeoutException {
      _setConnectionError('Истекло время подключения к роботу');
    }
  }

  void _setConnectionError(String message) {
    if (!mounted) return;
    setState(() {
      _status = 'Не подключено';
      _error = message;
      _connecting = false;
    });
  }

  void _connectionEnded(String message) {
    _socket = null;
    if (mounted) {
      setState(() {
        _status = 'Не подключено';
        _error = message;
        _connecting = false;
      });
    }
  }

  Future<void> _disconnect() async {
    _send(RobotProtocol.stop);
    _send(RobotProtocol.lookStop);
    final socket = _socket;
    _socket = null;
    socket?.destroy();
    try {
      await _wifiChannel.invokeMethod<void>('releaseWifi');
    } on PlatformException {
      // The TCP connection is already closed; Wi-Fi can still be managed in Settings.
    }
    if (mounted) {
      setState(() {
        _status = 'Не подключено';
        _error = null;
        _automatic = false;
        _keepDistance = false;
        _steady = false;
        _music = false;
      });
    }
  }

  bool _send(String command) {
    final socket = _socket;
    if (socket == null) return false;
    try {
      socket.add(Uint8List.fromList(command.codeUnits));
      return true;
    } on SocketException catch (error) {
      _connectionEnded('Ошибка отправки команды: ${error.message}');
      return false;
    }
  }

  Widget _holdButton(String command, String label, IconData icon) {
    final activeColor = Theme.of(context).colorScheme.primary;
    return GestureDetector(
      behavior: HitTestBehavior.opaque,
      onTapDown: (_) => _send(command),
      onTapUp: (_) => _send(RobotProtocol.stop),
      onTapCancel: () => _send(RobotProtocol.stop),
      child: Container(
        width: 76,
        height: 66,
        decoration: BoxDecoration(
          color: const Color(0xFF171F2B),
          borderRadius: BorderRadius.circular(20),
          border: Border.all(color: const Color(0xFF263242)),
        ),
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            Icon(icon, size: 25, color: activeColor),
            const SizedBox(height: 3),
            Text(label, style: const TextStyle(fontSize: 11)),
          ],
        ),
      ),
    );
  }

  Widget _movementPad() => Column(
        children: [
          _holdButton(RobotProtocol.forward, 'Вперёд', Icons.keyboard_arrow_up),
          const SizedBox(height: 8),
          Row(
            mainAxisAlignment: MainAxisAlignment.center,
            children: [
              _holdButton(RobotProtocol.left, 'Влево', Icons.keyboard_arrow_left),
              const SizedBox(width: 8),
              GestureDetector(
                onTap: () => _send(RobotProtocol.stop),
                child: Container(
                  width: 76,
                  height: 66,
                  decoration: BoxDecoration(
                    color: const Color(0xFF35201D),
                    borderRadius: BorderRadius.circular(20),
                    border: Border.all(color: const Color(0xFF60392F)),
                  ),
                  child: const Column(
                    mainAxisAlignment: MainAxisAlignment.center,
                    children: [
                      Icon(Icons.stop_rounded, color: Color(0xFFFF795E)),
                      Text('Стоп', style: TextStyle(fontSize: 11)),
                    ],
                  ),
                ),
              ),
              const SizedBox(width: 8),
              _holdButton(RobotProtocol.right, 'Вправо', Icons.keyboard_arrow_right),
            ],
          ),
          const SizedBox(height: 8),
          _holdButton(
            RobotProtocol.backward,
            'Назад',
            Icons.keyboard_arrow_down,
          ),
        ],
      );

  Widget _sectionTitle(String title, {String? trailing}) => Padding(
        padding: const EdgeInsets.only(bottom: 12, top: 22),
        child: Row(
          children: [
            Text(
              title,
              style: const TextStyle(fontSize: 16, fontWeight: FontWeight.w700),
            ),
            const Spacer(),
            if (trailing != null)
              Text(
                trailing,
                style: const TextStyle(color: Color(0xFF8794A5), fontSize: 12),
              ),
          ],
        ),
      );

  Widget _featureTile({
    required String title,
    required IconData icon,
    required bool enabled,
    required VoidCallback onTap,
  }) =>
      Expanded(
        child: InkWell(
          onTap: onTap,
          borderRadius: BorderRadius.circular(18),
          child: Container(
            padding: const EdgeInsets.symmetric(horizontal: 12, vertical: 14),
            decoration: BoxDecoration(
              color: enabled ? const Color(0xFF32271F) : const Color(0xFF171F2B),
              borderRadius: BorderRadius.circular(18),
              border: Border.all(
                color: enabled
                    ? const Color(0xFF8F5730)
                    : const Color(0xFF263242),
              ),
            ),
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Icon(
                  icon,
                  size: 20,
                  color: enabled
                      ? Theme.of(context).colorScheme.primary
                      : const Color(0xFF9AA7B8),
                ),
                const SizedBox(height: 9),
                Text(
                  title,
                  style: const TextStyle(fontSize: 12, fontWeight: FontWeight.w600),
                ),
                const SizedBox(height: 3),
                Text(
                  enabled ? 'Включено' : 'Выключено',
                  style: const TextStyle(
                    color: Color(0xFF8794A5),
                    fontSize: 10,
                  ),
                ),
              ],
            ),
          ),
        ),
      );

  void _setAutomatic(bool enabled) {
    if (!_isConnected) return;
    if (_send(enabled
        ? RobotProtocol.automaticOn
        : RobotProtocol.automaticOff)) {
      setState(() {
        _automatic = enabled;
        if (enabled) _keepDistance = false;
      });
    }
  }

  void _setKeepDistance(bool enabled) {
    if (!_isConnected) return;
    if (_send(enabled
        ? RobotProtocol.keepDistanceOn
        : RobotProtocol.keepDistanceOff)) {
      setState(() {
        _keepDistance = enabled;
        if (enabled) _automatic = false;
      });
    }
  }

  void _setSteady(bool enabled) {
    if (!_isConnected) return;
    if (_send(enabled ? RobotProtocol.steadyOn : RobotProtocol.steadyOff)) {
      setState(() => _steady = enabled);
    }
  }

  void _setMusic(bool enabled) {
    if (!_isConnected) return;
    if (_send(enabled ? RobotProtocol.musicOn : RobotProtocol.musicOff)) {
      setState(() => _music = enabled);
    }
  }

  Future<void> _sendLight() async {
    final socket = _socket;
    if (socket == null) return;

    final command = RobotProtocol.lightModeFromArgb(
      _lightColor.toARGB32(),
      _lightEffect,
    );
    try {
      socket.write('\n$command\n');
      await socket.flush();
    } on SocketException catch (error) {
      _connectionEnded('Ошибка отправки подсветки: ${error.message}');
    }
  }

  @override
  Widget build(BuildContext context) => Scaffold(
        body: SafeArea(
          child: SingleChildScrollView(
            padding: const EdgeInsets.fromLTRB(20, 12, 20, 28),
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Row(
                  children: [
                    Container(
                      width: 42,
                      height: 42,
                      decoration: BoxDecoration(
                        color: const Color(0xFF251E19),
                        borderRadius: BorderRadius.circular(14),
                      ),
                      child: const Icon(
                        Icons.smart_toy_outlined,
                        color: Color(0xFFFF9B52),
                      ),
                    ),
                    const SizedBox(width: 12),
                    const Column(
                      crossAxisAlignment: CrossAxisAlignment.start,
                      children: [
                        Text(
                          'HexRobot',
                          style: TextStyle(
                            fontSize: 20,
                            fontWeight: FontWeight.w800,
                          ),
                        ),
                        Text(
                          'ПУЛЬТ ADA033',
                          style: TextStyle(
                            color: Color(0xFF8794A5),
                            fontSize: 10,
                            letterSpacing: 1.5,
                          ),
                        ),
                      ],
                    ),
                    const Spacer(),
                    Container(
                      width: 9,
                      height: 9,
                      decoration: BoxDecoration(
                        shape: BoxShape.circle,
                        color: _isConnected
                            ? const Color(0xFF57D99A)
                            : const Color(0xFF657184),
                      ),
                    ),
                    const SizedBox(width: 8),
                    Text(
                      _isConnected ? 'НА СВЯЗИ' : 'ОФЛАЙН',
                      style: const TextStyle(
                        fontSize: 10,
                        letterSpacing: 0.8,
                        color: Color(0xFFB4BECA),
                      ),
                    ),
                  ],
                ),
                const SizedBox(height: 18),
                Container(
                  height: 160,
                  width: double.infinity,
                  clipBehavior: Clip.antiAlias,
                  decoration: BoxDecoration(
                    color: const Color(0xFF121A25),
                    borderRadius: BorderRadius.circular(24),
                    border: Border.all(color: const Color(0xFF263242)),
                  ),
                  child: Stack(
                    alignment: Alignment.center,
                    children: [
                      Image.asset(
                        'assets/ADA033.jpg',
                        fit: BoxFit.contain,
                        height: 150,
                        errorBuilder: (_, _, _) => const Icon(
                          Icons.smart_toy_outlined,
                          size: 72,
                          color: Color(0xFF536174),
                        ),
                      ),
                      Positioned(
                        left: 14,
                        top: 14,
                        child: DecoratedBox(
                          decoration: BoxDecoration(
                            color: const Color(0xCC0B1018),
                            borderRadius: BorderRadius.circular(30),
                          ),
                          child: const Padding(
                            padding: EdgeInsets.symmetric(
                              horizontal: 11,
                              vertical: 7,
                            ),
                            child: Text(
                              'ШЕСТИНОГИЙ РОБОТ',
                              style: TextStyle(
                                fontSize: 9,
                                letterSpacing: 1,
                                color: Color(0xFFCED6E0),
                              ),
                            ),
                          ),
                        ),
                      ),
                    ],
                  ),
                ),
                const SizedBox(height: 14),
                Container(
                  padding: const EdgeInsets.all(14),
                  decoration: BoxDecoration(
                    color: const Color(0xFF121A25),
                    borderRadius: BorderRadius.circular(18),
                    border: Border.all(color: const Color(0xFF263242)),
                  ),
                  child: Row(
                    children: [
                      Icon(
                        _isConnected ? Icons.wifi : Icons.wifi_off,
                        color: _isConnected
                            ? const Color(0xFF57D99A)
                            : const Color(0xFF9AA7B8),
                        size: 20,
                      ),
                      const SizedBox(width: 10),
                      Expanded(
                        child: Column(
                          crossAxisAlignment: CrossAxisAlignment.start,
                          children: [
                            Text(
                              _status,
                              style: const TextStyle(
                                fontSize: 12,
                                fontWeight: FontWeight.w600,
                              ),
                            ),
                            if (_error != null)
                              Text(
                                _error!,
                                style: const TextStyle(
                                  fontSize: 10,
                                  color: Color(0xFFFF8C78),
                                ),
                              ),
                          ],
                        ),
                      ),
                      const SizedBox(width: 8),
                      FilledButton(
                        onPressed: _connecting
                            ? null
                            : _isConnected
                                ? _disconnect
                                : _connect,
                        style: FilledButton.styleFrom(
                          backgroundColor: const Color(0xFFFF8A35),
                          foregroundColor: const Color(0xFF1A120C),
                          padding: const EdgeInsets.symmetric(horizontal: 15),
                        ),
                        child: Text(
                          _connecting
                              ? '…'
                              : _isConnected
                                  ? 'Отключить'
                                  : 'Подключить',
                        ),
                      ),
                    ],
                  ),
                ),
                _sectionTitle('Движение', trailing: 'НАЖМИ И УДЕРЖИВАЙ'),
                Center(child: _movementPad()),
                _sectionTitle('Поворот головы'),
                Row(
                  children: [
                    Expanded(
                      child: _directionButton(
                        RobotProtocol.lookLeft,
                        RobotProtocol.lookStop,
                        'Повернуть влево',
                        Icons.rotate_left,
                      ),
                    ),
                    const SizedBox(width: 10),
                    Expanded(
                      child: _directionButton(
                        RobotProtocol.lookRight,
                        RobotProtocol.lookStop,
                        'Повернуть вправо',
                        Icons.rotate_right,
                      ),
                    ),
                  ],
                ),
                _sectionTitle('Режимы робота'),
                Row(
                  children: [
                    _featureTile(
                      title: 'Автообход',
                      icon: Icons.route,
                      enabled: _automatic,
                      onTap: () => _setAutomatic(!_automatic),
                    ),
                    const SizedBox(width: 10),
                    _featureTile(
                      title: 'Держать дистанцию',
                      icon: Icons.social_distance,
                      enabled: _keepDistance,
                      onTap: () => _setKeepDistance(!_keepDistance),
                    ),
                  ],
                ),
                const SizedBox(height: 10),
                Row(
                  children: [
                    _featureTile(
                      title: 'Баланс',
                      icon: Icons.balance,
                      enabled: _steady,
                      onTap: () => _setSteady(!_steady),
                    ),
                    const SizedBox(width: 10),
                    _featureTile(
                      title: 'Музыка',
                      icon: Icons.music_note,
                      enabled: _music,
                      onTap: () => _setMusic(!_music),
                    ),
                  ],
                ),
                _sectionTitle('Подсветка'),
                Container(
                  padding: const EdgeInsets.all(14),
                  decoration: BoxDecoration(
                    color: const Color(0xFF121A25),
                    borderRadius: BorderRadius.circular(18),
                    border: Border.all(color: const Color(0xFF263242)),
                  ),
                  child: Column(
                    children: [
                      Row(
                        children: [
                          _colorDot(const Color(0xFF28C7FA)),
                          _colorDot(const Color(0xFFFF4E6A)),
                          _colorDot(const Color(0xFF53E28A)),
                          _colorDot(const Color(0xFFFFC857)),
                          _colorDot(const Color(0xFFFFFFFF)),
                          const Spacer(),
                          DropdownButton<String>(
                            value: _lightEffect,
                            underline: const SizedBox.shrink(),
                            items: const [
                              DropdownMenuItem(
                                value: 'breath',
                                child: Text('Дыхание'),
                              ),
                              DropdownMenuItem(
                                value: 'flowing',
                                child: Text('Бегущий свет'),
                              ),
                              DropdownMenuItem(
                                value: 'rainbow',
                                child: Text('Радуга'),
                              ),
                              DropdownMenuItem(
                                value: 'police',
                                child: Text('Полиция'),
                              ),
                            ],
                            onChanged: (value) {
                              if (value != null) {
                                setState(() => _lightEffect = value);
                                unawaited(_sendLight());
                              }
                            },
                          ),
                        ],
                      ),
                      const SizedBox(height: 10),
                      SizedBox(
                        width: double.infinity,
                        child: OutlinedButton.icon(
                          onPressed: _sendLight,
                          icon: const Icon(Icons.light_mode_outlined),
                          label: const Text('Применить подсветку'),
                        ),
                      ),
                    ],
                  ),
                ),
                const SizedBox(height: 20),
                const Center(
                  child: Text(
                    'HexRobot  •  ADA033',
                    style: TextStyle(
                      color: Color(0xFF657184),
                      fontSize: 11,
                      letterSpacing: 0.5,
                    ),
                  ),
                ),
              ],
            ),
          ),
        ),
      );

  Widget _directionButton(
    String command,
    String stopCommand,
    String label,
    IconData icon,
  ) =>
      GestureDetector(
        behavior: HitTestBehavior.opaque,
        onTapDown: (_) => _send(command),
        onTapUp: (_) => _send(stopCommand),
        onTapCancel: () => _send(stopCommand),
        child: Container(
          height: 54,
          decoration: BoxDecoration(
            color: const Color(0xFF171F2B),
            borderRadius: BorderRadius.circular(16),
            border: Border.all(color: const Color(0xFF263242)),
          ),
          child: Row(
            mainAxisAlignment: MainAxisAlignment.center,
            children: [
              Icon(icon, size: 19, color: const Color(0xFFFF9B52)),
              const SizedBox(width: 7),
              Text(label, style: const TextStyle(fontSize: 12)),
            ],
          ),
        ),
      );

  Widget _colorDot(Color color) => Padding(
        padding: const EdgeInsets.only(right: 10),
        child: GestureDetector(
          onTap: () {
            setState(() {
              _lightColor = color;
              if (_lightEffect == 'rainbow') {
                _lightEffect = 'breath';
              }
            });
            unawaited(_sendLight());
          },
          child: Container(
            width: 25,
            height: 25,
            decoration: BoxDecoration(
              color: color,
              shape: BoxShape.circle,
              border: Border.all(
                color: _lightColor == color ? Colors.white : Colors.transparent,
                width: 2,
              ),
            ),
          ),
        ),
      );
}
