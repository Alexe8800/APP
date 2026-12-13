import 'package:flutter_test/flutter_test.dart';
import 'package:hexrobot/robot_protocol.dart';

void main() {
  test('uses the exact movement and stop commands expected by the firmware', () {
    expect(RobotProtocol.forward, 'forward');
    expect(RobotProtocol.backward, 'backward');
    expect(RobotProtocol.left, 'left');
    expect(RobotProtocol.right, 'right');
    expect(RobotProtocol.stop, 'DTS');
  });

  test('formats light commands for the firmware parser', () {
    expect(
      RobotProtocol.lightMode(255, 0, 64, 'breath'),
      'lightMode[255,0,64]breath',
    );
    expect(
      RobotProtocol.lightModeFromArgb(0xFF28C7FA, 'flowing'),
      'lightMode[40,199,250]flowing',
    );
  });
}
