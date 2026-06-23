# Quickstart

This file is the shortest path to using this skill correctly.

## What this skill contains

- local code rules in `../coding-rule.md`
- reusable code scaffold in `../resource/code-base`
- a complete example robot in `../resource/example-robot`
- local WPILib markdown docs in `../resource/wpilib-docs`

## What to do first on a task

1. Read `../coding-rule.md`.
2. Read `./workflow-checklist.md`.
3. Inspect the target repository.
4. Compare against `../resource/code-base` and `../resource/example-robot`.
5. If behavior is unclear, search `../resource/wpilib-docs`.

## Default implementation choices

- roller -> `MotorSubsystem`
- pivot / extension / arm / hood -> `PositionMotorSubsystem`
- flywheel / shooter -> `VelocityMotorSubsystem`
- swerve drive behavior -> `Swerve` + `SwerveCommands`
- beam break -> `BeamBreak`
- vision localization -> `LimelightSubsystem`

## Build note

Use the WPILib JDK when compiling:

- `C:\Users\Public\wpilib\2026\jdk`

## When starting a new project

Start from `../resource/code-base` rather than generating a robot project from scratch.
