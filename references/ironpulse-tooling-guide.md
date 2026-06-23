# IronPulse Tooling Guide

This file summarizes the most useful reusable tools in `lib.ironpulse`.

Reference implementations are bundled in `../resource/code-base` and `../resource/example-robot`.

## `lib.ironpulse.subsystem`

- `MotorSubsystem`: simple single-motor base
- `PositionMotorSubsystem`: motion-magic / position control base
- `VelocityMotorSubsystem`: velocity control base
- `SubsystemConfig`: primary configuration object for motorized mechanisms
- `BeamBreak`: debounced sensor wrapper with wait-style commands

Use these before writing subsystem logic from scratch.

## `lib.ironpulse.io`

- `MotorIO`: abstraction for motors
- `MotorIOTalonFX`: real Phoenix 6 TalonFX implementation
- `MotorIOSim`: simulated motor implementation
- `CANCoderIO*`, `BeamBreakIO*`: reusable sensor IO layers

Keep hardware access in IO classes when following project style.

## `lib.ironpulse.swerve`

- `Swerve`: full drivetrain subsystem
- `SwerveCommands`: joystick drive, reset, x-lock, path following, sysid helpers
- `SwerveConfig`: geometry and module config
- `SwerveLimit`: chassis-level limits
- `SwerveModuleLimit`: module-level limits

If a user asks to change drivetrain response, inspect both `SwerveLimit` and `SwerveModuleLimit`.

## `lib.ironpulse.limelight`

- `LimelightSubsystem`: manages cameras and injects vision measurements
- `LimelightIOReal`: real Limelight implementation
- `LimelightIOConfig`: mount position, MegaTag2, and IMU-related options
- `Localizable`: interface used by consumers such as `Swerve`

Use this stack for pose-based vision, not just simple angle offsets.

## `lib.ironpulse.command`

- `SysIdCommand`: reusable system identification wrapper
- `RumbleCommand` / `RumbleWhenCommand`: operator feedback helpers
- `DecisionTree` / `DecisionTreeCommand`: reusable conditional execution structure
- `VisualizeProjectileShot`: projectile/path visualization helper

## `lib.ironpulse.display`

- `FieldView`: wrapper around `Field2d`

Useful for showing robot pose, target poses, and trajectories on dashboards.

## `lib.ironpulse.math`

- filters
- transform recording / lookup
- obstacle modeling
- general math helpers

Use these utilities before adding ad-hoc equivalents.

## `lib.ironpulse.utils`

- `AllianceFlipUtil`: alliance-aware field coordinate flipping
- `LoggedTracer`: timing/log helper
- `PhoenixUtils`: Phoenix retry/registration helpers
- `ReloadableChooser`, `EdgedBoolean`, `TimeDelayedBoolean`

Use `AllianceFlipUtil` whenever field constants depend on alliance side.
