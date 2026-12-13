class RobotProtocol {
  const RobotProtocol._();

  static const forward = 'forward';
  static const backward = 'backward';
  static const left = 'left';
  static const right = 'right';
  static const stop = 'DTS';

  static const lookLeft = 'lookleft';
  static const lookRight = 'lookright';
  static const lookStop = 'LRStop';

  static const automaticOn = 'automatic';
  static const automaticOff = 'automaticOff';
  static const keepDistanceOn = 'keepDistance';
  static const keepDistanceOff = 'keepDistanceOff';
  static const steadyOn = 'steady';
  static const steadyOff = 'steadyOff';
  static const musicOn = 'Buzzer_Music';
  static const musicOff = 'Buzzer_Music_Off';

  static String lightMode(int red, int green, int blue, String effect) =>
      'lightMode[$red,$green,$blue]$effect';

  static String lightModeFromArgb(int argb, String effect) => lightMode(
        (argb >> 16) & 0xFF,
        (argb >> 8) & 0xFF,
        argb & 0xFF,
        effect,
      );
}
