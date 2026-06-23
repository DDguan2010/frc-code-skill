package frc.robot;

import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.geometry.Translation3d;

public final class FieldConstants {
  public static final double fieldLength = 17.548;
  public static final double fieldWidth = 8.052;

  public static class Hub {
    public static final Translation3d TARGET =
        new Translation3d(fieldLength / 2.0, fieldWidth / 2.0, 0.0);

    public static Translation2d getTarget2d() {
      return TARGET.toTranslation2d();
    }
  }

  private FieldConstants() {}
}
