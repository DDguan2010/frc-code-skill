// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.DegreesPerSecond;
import static edu.wpi.first.units.Units.MetersPerSecond;

import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Constants.OperatorConstants;
import lib.ironpulse.display.FieldView;
import lib.ironpulse.swerve.Swerve;
import lib.ironpulse.swerve.SwerveCommands;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  private final Swerve swerve;

  private final CommandXboxController driverController =
      new CommandXboxController(OperatorConstants.kDriverControllerPort);

  private final SendableChooser<Command> autoChooser = new SendableChooser<>();

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    swerve = null;
    FieldView.Init();
    configureBindings();
    autoChooser.setDefaultOption("Do nothing", Commands.none());
    autoChooser.addOption("Reset Field View", Commands.runOnce(() -> FieldView.updateRobotPose(new Pose3d().toPose2d())));
    SmartDashboard.putData("Auto Chooser", autoChooser);
  }

  /**
   * Use this method to define your trigger->command mappings.
   */
  private void configureBindings() {
    if (swerve != null) {
      swerve.setDefaultCommand(
          SwerveCommands.driveWithJoystick(
              swerve,
              driverController::getLeftX,
              driverController::getLeftY,
              driverController::getRightX,
              swerve::getEstimatedPose,
              MetersPerSecond.of(0.1),
              DegreesPerSecond.of(5)));

      driverController.x().whileTrue(SwerveCommands.xLock(swerve));
      driverController.start().onTrue(SwerveCommands.reset(swerve, new Pose3d()));
    }

    driverController.a().onTrue(Commands.runOnce(() -> FieldView.updateRobotPose(new Pose3d().toPose2d())));
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    return autoChooser.getSelected();
  }
}
