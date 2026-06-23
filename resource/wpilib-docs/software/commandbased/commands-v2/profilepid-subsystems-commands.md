# Combining Motion Profiling and PID in Command-Based

> **Note:** For a description of the WPILib PID control features used by these command-based wrappers, see docs/software/advanced-controls/controllers/pidcontroller:PID Control in WPILib.

A common FRC controls solution is to pair a trapezoidal motion profile for setpoint generation with a PID controller for setpoint tracking. To facilitate this, WPILib includes its own ProfiledPIDController class. The following example is from the RapidReactCommandBot example project ([Java](https://github.com/wpilibsuite/allwpilib/tree/v2027.0.0-alpha-6/wpilibjExamples/src/main/java/org/wpilib/examples/rapidreactcommandbot)_, [C++](https://github.com/wpilibsuite/allwpilib/tree/v2027.0.0-alpha-6/wpilibcExamples/src/main/cpp/examples/RapidReactCommandBot)_) and shows how `ProfiledPIDController` can be used within the command-based framework to turn a drivetrain to a specified angle:

### Java

 :sync: Java

 :language: java
 :lines: 5-
 :lineno-match:

### C++ (Header)

 :sync: C++ (Header)

 :language: c++
 :lines: 5-
 :lineno-match:

### C++ (Source)

 :sync: C++ (Source)

 :language: c++
 :lines: 5-
 :lineno-match:

`turnToAngleCommand` uses a ProfiledPIDController to smoothly turn the drivetrain. The `startRun` command factory is used to reset the `ProfiledPIDController` when the command is scheduled to avoid unwanted behavior, and to calculate PID and feedforward outputs to pass into the `arcadeDrive` method in order to drive the robot. The command is decorated using the `until` decorator to end the command when the ProfiledPIDController is finished with the profile. To ensure the drivetrain stops when the command ends, the `finallyDo` decorator is used to stop the drivetrain by setting the speed to zero.
