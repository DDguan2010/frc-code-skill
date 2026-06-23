# frc-code-base

Reusable FRC Java base project built from the `2026-offseason-robot-10541` codebase.

## Included

- WPILib + GradleRIO project structure
- `lib.ironpulse` reusable robot library
- `lib.ntext` annotation processor utilities
- AdvantageKit, Phoenix 6, and PathPlanner vendordeps
- Minimal `frc.robot` skeleton with `Robot`, `RobotContainer`, constants, and placeholder autos
- Example mechanism subsystem templates under `src/main/java/frc/robot/subsystems/examples`

## Removed

- Season-specific mechanisms, shooter logic, intake logic, field constants, and auto-aim code
- Generated build output and simulation logs

## Next steps

- Replace placeholder configs in `frc.robot` with your robot's real CAN IDs and geometry
- Create your own subsystems and commands using the `examples` package as a reference
- Add back swerve hardware configuration if this robot will use the included `lib.ironpulse.swerve` stack
