import 'package:flutter_test/flutter_test.dart';
import 'package:hexrobot/main.dart';

void main() {
  testWidgets('shows the Russian ADA033 control screen', (tester) async {
    await tester.pumpWidget(const HexRobotApp());

    expect(find.text('HexRobot'), findsOneWidget);
    expect(find.text('Движение'), findsOneWidget);
    expect(find.text('Подключить'), findsOneWidget);
    expect(find.text('Автообход'), findsOneWidget);
  });
}
