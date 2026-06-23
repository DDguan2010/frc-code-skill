package frc.robot.subsystems.examples;

import static edu.wpi.first.units.Units.Degrees;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj2.command.Command;
import lib.ironpulse.io.MotorIO;
import lib.ironpulse.io.MotorInputsAutoLogged;
import lib.ironpulse.subsystem.SubsystemConfig;
import lib.ironpulse.subsystem.position.PositionMotorSubsystem;
import lib.ironpulse.subsystem.position.PositionParamSources;

public class ExamplePivotSubsystem extends PositionMotorSubsystem<MotorInputsAutoLogged, MotorIO, Angle> {
  private static final Angle MIN_ANGLE = Degrees.of(0.0);
  private static final Angle HOME_ANGLE = Degrees.of(10.0);
  private static final Angle SCORE_ANGLE = Degrees.of(35.0);
  private static final Angle DEGREES_PER_ROTATION = Degrees.of(360.0);

  public ExamplePivotSubsystem(
      SubsystemConfig config,
      MotorInputsAutoLogged inputs,
      MotorIO io,
      PositionParamSources params) {
    super(config, inputs, io, params, HOME_ANGLE, DEGREES_PER_ROTATION);
  }

  public Command home() {
    return runMotionMagic(HOME_ANGLE);
  }

  public Command score() {
    return runMotionMagic(SCORE_ANGLE);
  }

  public Command stow() {
    return runMotionMagic(MIN_ANGLE);
  }
}
