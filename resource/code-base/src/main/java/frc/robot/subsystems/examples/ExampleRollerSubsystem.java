package frc.robot.subsystems.examples;

import edu.wpi.first.wpilibj2.command.Command;
import lib.ironpulse.io.MotorIO;
import lib.ironpulse.io.MotorInputsAutoLogged;
import lib.ironpulse.subsystem.MotorSubsystem;
import lib.ironpulse.subsystem.SubsystemConfig;

public class ExampleRollerSubsystem extends MotorSubsystem<MotorInputsAutoLogged, MotorIO> {
  public ExampleRollerSubsystem(SubsystemConfig config, MotorInputsAutoLogged inputs, MotorIO io) {
    super(config, inputs, io);
  }

  public Command intake() {
    return runDutyCycle(0.5);
  }

  public Command outtake() {
    return runDutyCycle(-0.5);
  }

  public Command idle() {
    return runDutyCycle(0.0);
  }
}
