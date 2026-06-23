package frc.robot.subsystems.Configs;

import static edu.wpi.first.units.Units.DegreesPerSecond;
import static edu.wpi.first.units.Units.DegreesPerSecondPerSecond;
import static edu.wpi.first.units.Units.MetersPerSecond;
import static edu.wpi.first.units.Units.MetersPerSecondPerSecond;

import lib.ironpulse.swerve.SwerveLimit;
import lib.ironpulse.swerve.SwerveModuleLimit;

public final class ExampleSwerveConfig {
  public static final SwerveModuleLimit kDefaultModuleLimit =
      SwerveModuleLimit.builder()
          .maxDriveVelocity(MetersPerSecond.of(4.5))
          .maxDriveAcceleration(MetersPerSecondPerSecond.of(20.0))
          .maxSteerAngularVelocity(DegreesPerSecond.of(720.0))
          .maxSteerAngularAcceleration(DegreesPerSecondPerSecond.of(1440.0))
          .build();

  public static final SwerveLimit kDefaultSwerveLimit =
      SwerveLimit.builder()
          .maxLinearVelocity(MetersPerSecond.of(4.0))
          .maxSkidAcceleration(MetersPerSecondPerSecond.of(20.0))
          .maxAngularVelocity(DegreesPerSecond.of(720.0))
          .maxAngularAcceleration(DegreesPerSecondPerSecond.of(1440.0))
          .build();

  private ExampleSwerveConfig() {}
}
