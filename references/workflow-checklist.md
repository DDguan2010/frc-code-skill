# FRC Workflow Checklist

Use this checklist when producing FRC code.

## 1. Understand the task type

Determine whether the user wants:

- a new subsystem
- a new command
- a control binding change
- a hardware configuration change
- swerve behavior change
- vision / localization work
- simulation support
- a code review / explanation

## 2. Read local patterns first

Before implementing, inspect:

- target repository structure
- existing `RobotContainer`
- existing subsystem base classes
- related command patterns
- local coding rules
- bundled scaffold in `../resource/code-base`
- bundled real example in `../resource/example-robot`

## 3. Choose the right abstraction

Default choices:

- roller -> `MotorSubsystem`
- pivot/arm/hood/elevator -> `PositionMotorSubsystem`
- shooter/flywheel -> `VelocityMotorSubsystem`
- drivetrain -> `Swerve` + `SwerveCommands`
- beam break -> `BeamBreak`
- pose vision -> `LimelightSubsystem`

## 4. Preserve architecture quality

- keep `Robot` thin
- avoid business logic in `RobotContainer` if it grows too much
- do not mix direct hardware calls into high-level commands when IO abstractions already exist
- keep simulation support when feasible

## 5. Validate the change

- compile with GradleRIO
- use the WPILib JDK if system Java is incompatible
- prefer targeted checks before broad checks

WPILib JDK path on this machine:

- `C:\Users\Public\wpilib\2026\jdk`

## 6. Communicate assumptions

Always call out:

- missing CAN IDs or hardware mapping assumptions
- tuning values left as placeholders
- simulation limitations
- required user follow-up on real robot
