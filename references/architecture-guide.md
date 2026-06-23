# FRC Architecture Guide

Use bundled examples under `../resource/example-robot` and `../resource/code-base` while reading this guide.

## Preferred Top-Level Structure

- `frc.robot.Main`: standard WPILib entrypoint
- `frc.robot.Robot`: lifecycle and scheduler only
- `frc.robot.RobotContainer`: subsystem construction, bindings, autonomous chooser
- `frc.robot.Constants` and `frc.robot.RobotConstants`: operator ports, bus names, timing, global constants
- `frc.robot.commands`: robot-specific high-level commands
- `frc.robot.subsystems`: robot-specific subsystems and configs
- `lib.ironpulse`: reusable library layer
- `lib.ntext`: NetworkTables-backed annotation tools

## Thin Robot Rule

`Robot` should mainly do:

- start AdvantageKit logging
- call `CommandScheduler.getInstance().run()` in `robotPeriodic()`
- schedule autonomous on `autonomousInit()`
- cancel or transition commands on mode changes

Avoid placing mechanism logic directly in `Robot`.

## RobotContainer Rule

`RobotContainer` is the assembly point.

It should:

- construct subsystems
- pick real vs sim IO implementations
- configure button bindings
- expose `getAutonomousCommand()`

It should not become a dumping ground for detailed mechanism behavior. If logic grows, move it into commands or subsystem methods.

## Real / Sim Split

Prefer the local IO split pattern:

- high-level subsystem contains behavior
- IO implementation contains device access
- `RobotBase.isReal()` selects the concrete implementation

Examples:

- `MotorIOTalonFX` vs `MotorIOSim`
- `ImuIOPigeon` vs `ImuIOSim`
- `SwerveModuleIOMK5N` vs `SwerveModuleIOSimpleSim`

## Mechanism Patterns

### Open-loop mechanism

Use `MotorSubsystem` for simple rollers or conveyors.

Typical commands:

- `intake()` -> `runDutyCycle(...)`
- `outtake()` -> `runDutyCycle(...)`
- `idle()` or `runStop()`

### Position-controlled mechanism

Use `PositionMotorSubsystem` for:

- hood
- arm
- pivot
- elevator
- telescoping extension

Typical commands:

- `home()`
- `stow()`
- `score()`
- `runMotionMagic(...)`
- `waitUntilAtGoal()`

### Velocity-controlled mechanism

Use `VelocityMotorSubsystem` for:

- shooter flywheel
- controlled rollers requiring stable velocity

Typical commands:

- `spinUp()`
- `stopFlywheel()`
- `velocityAtGoal()`

## Swerve Pattern

Use the reusable `lib.ironpulse.swerve` stack when possible.

Key classes:

- `Swerve`
- `SwerveCommands`
- `SwerveConfig`
- `SwerveLimit`
- `SwerveModuleLimit`

Expected responsibilities:

- `Swerve` owns pose estimation and module control
- `SwerveCommands` owns common drive and auto-drive command factories
- robot project layer owns robot-specific configs and high-level driving behavior

## Vision Pattern

Preferred pattern:

- Limelight calculates robot field pose from AprilTags
- `LimelightSubsystem` validates and logs measurements
- `SwerveDrivePoseEstimator3d` fuses odometry + vision

Do not assume raw `tx/ty` alone is a full localization solution.

## Logging Pattern

AdvantageKit is the default observability layer.

Prefer:

- `Logger.processInputs(...)` for IO inputs
- `Logger.recordOutput(...)` for command/state outputs
- preserving existing signal names unless there is a strong reason to rename
