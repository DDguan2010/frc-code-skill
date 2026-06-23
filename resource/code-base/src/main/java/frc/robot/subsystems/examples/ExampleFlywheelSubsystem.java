package frc.robot.subsystems.examples;

import static edu.wpi.first.units.Units.RotationsPerSecond;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj2.command.Command;
import lib.ironpulse.io.MotorIO;
import lib.ironpulse.io.MotorInputsAutoLogged;
import lib.ironpulse.subsystem.SubsystemConfig;
import lib.ironpulse.subsystem.velocity.VelocityMotorSubsystem;
import lib.ironpulse.subsystem.velocity.VelocityParamSources;

public class ExampleFlywheelSubsystem extends VelocityMotorSubsystem<MotorInputsAutoLogged, MotorIO> {
  private static final AngularVelocity TARGET_SPEED = RotationsPerSecond.of(40.0);

  public ExampleFlywheelSubsystem(
      SubsystemConfig config,
      MotorInputsAutoLogged inputs,
      MotorIO io,
      VelocityParamSources params) {
    super(config, inputs, io, params);
  }

  public Command spinUp() {
    return runVelVolt(TARGET_SPEED);
  }

  public Command stopFlywheel() {
    return runVelVolt(RotationsPerSecond.zero());
  }
}
