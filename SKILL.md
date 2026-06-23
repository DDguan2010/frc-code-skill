---
name: frc-code-skill
description: Use when writing, modifying, reviewing, scaffolding, or explaining Java FRC robot code. Covers WPILib command-based projects, Phoenix 6, AdvantageKit, PathPlanner, Limelight, simulation, and the local ironpulse framework. Use for new subsystems, commands, swerve, localization, mechanism control, and robot project setup.
---

# FRC Code Skill

This is a self-contained local skill for AI-assisted FRC Java development.

Everything needed by this skill lives inside this folder.

## Skill Mission

Produce high-quality FRC Java robot code that is:

- correct for WPILib command-based architecture
- aligned with the local IronPulse coding rules
- consistent with the local `lib.ironpulse` reusable framework
- simulation-aware when practical
- immediately useful for new robot projects or ongoing robot code changes

## Read Order

When this skill is used, read these files in order before making significant code changes:

1. `./coding-rule.md`
2. `./references/quickstart.md`
3. `./references/architecture-guide.md`
4. `./references/ironpulse-tooling-guide.md`
5. `./references/workflow-checklist.md`
6. `./references/wpilib-reference-map.md`

Then use these bundled resources as source material:

- Base scaffold: `./resource/code-base`
- Example full robot: `./resource/example-robot`
- WPILib markdown docs: `./resource/wpilib-docs`

## Hard Rules

- Prefer command-based structure: `Robot` -> `RobotContainer` -> `Subsystems` + `Commands`.
- Keep `Robot` thin.
- Use WPILib `Units` types when unit ambiguity exists.
- Use `Optional<T>` for nullable semantics where appropriate.
- Follow naming and formatting rules in `coding-rule.md`.
- Avoid blocking loops, sleeps, and long synchronous waits in robot logic.
- Reuse `lib.ironpulse` abstractions before writing duplicate mechanism infrastructure.
- Preserve simulation compatibility when the surrounding code already supports real/sim split.
- If changing reusable drivetrain, vision, or mechanism infrastructure, consider whether the change belongs in `lib.ironpulse` instead of a single robot project.

## Default Design Choices

Unless the repo clearly uses a different pattern:

- simple roller / intake / conveyor -> extend `MotorSubsystem`
- pivot / hood / extension / arm / elevator -> extend `PositionMotorSubsystem`
- shooter / flywheel -> extend `VelocityMotorSubsystem`
- beam-break based game-piece sensing -> use `BeamBreak`
- drivetrain commands -> prefer `SwerveCommands`
- localization vision -> use `LimelightSubsystem` as pose-measurement input to a pose estimator
- hardware configuration -> use `SubsystemConfig`
- logging -> keep AdvantageKit logging and add useful outputs when needed

## Detailed Execution Workflow

For any coding task, follow this procedure.

### 1. Classify the request

Decide whether the user wants:

- explanation / review only
- a new subsystem
- a new command
- a new control binding
- a mechanism config change
- swerve behavior changes
- Limelight / localization work
- simulation work
- a fresh project scaffold

### 2. Read local patterns before coding

Inspect the target repository first.

Always compare against:

- the bundled base scaffold in `./resource/code-base`
- the bundled example robot in `./resource/example-robot`

Do not jump straight to generic internet-style WPILib examples if the local patterns already solve the same problem.

### 3. Choose the right abstraction

Before writing a subsystem, explicitly check whether it should be built from:

- `MotorSubsystem`
- `PositionMotorSubsystem`
- `VelocityMotorSubsystem`
- `BeamBreak`
- `Swerve`
- `LimelightSubsystem`

If one of these fits, use it instead of inventing a brand new base pattern.

### 4. Use local docs when behavior is uncertain

If you are unsure about:

- command scheduler semantics
- units usage
- simulation behavior
- odometry / pose estimator usage
- trajectory or path planning APIs
- dashboard / NetworkTables behavior

search the bundled docs under `./resource/wpilib-docs` before guessing.

### 5. Preserve architecture quality

- keep `Robot` lifecycle-only
- keep hardware access in IO classes when that pattern already exists
- keep `RobotContainer` focused on assembly and bindings
- move large behavior into commands or subsystem methods
- avoid deeply nested control flow when a guard clause or helper method is clearer

### 6. Validate using the right Java toolchain

If building locally, prefer the WPILib JDK:

- `C:\Users\Public\wpilib\2026\jdk`

If Gradle fails under a newer system Java, switch to the WPILib JDK before blaming the project.

### 7. Communicate assumptions

When finishing, clearly call out:

- placeholder tuning values
- missing hardware mapping assumptions
- simulation limitations
- real-robot verification still needed

## Bundled Resource Purpose

### `./resource/code-base`

Use this as the preferred base for new code generation and scaffolding.

It includes:

- project structure
- vendordeps
- reusable `lib.ironpulse`
- reusable `lib.ntext`
- example mechanism templates

### `./resource/example-robot`

Use this as a reference for how the reusable framework is applied in a real project.

Look here for:

- subsystem assembly patterns
- button binding patterns
- limelight localization integration
- swerve configuration usage
- shooter / hood / intake implementation examples

### `./resource/wpilib-docs`

Use this for authoritative WPILib behavior and library guidance.

## Review Mode Guidance

If the user asks for review, prioritize findings in this order:

- command requirement conflicts
- lifecycle or scheduler misuse
- unit / dimension mistakes
- inversion / CAN ID / gear ratio mistakes
- unsafe mechanism control
- simulation divergence
- pose-estimation / vision misuse
- brittle assumptions around sensors or target detection

## Deliverable Expectations

Your response should usually include:

- actual code changes or concrete guidance
- relevant file paths
- explanation of behavior change
- validation status
- assumptions still needing human confirmation

## Reference Files

- `./references/quickstart.md`
- `./references/architecture-guide.md`
- `./references/ironpulse-tooling-guide.md`
- `./references/wpilib-reference-map.md`
- `./references/workflow-checklist.md`
