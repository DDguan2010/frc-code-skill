# Creating a Robot Program

Once everything is installed, we're ready to create a robot program. WPILib comes with several templates for robot programs. Use of these templates is highly recommended for new users; however, advanced users are free to write their own robot code from scratch.

## Choosing a Base Class

To start a project using one of the WPILib robot program templates, users must first choose a base class for their robot. Users subclass these base classes to create their primary Robot class, which controls the main flow of the robot program. There are various choices available for the base class:

### TimedRobot

Documentation:
[Java](https://github.wpilib.org/allwpilib/docs/beta/java/org/wpilib/framework/TimedRobot.html)
- [C++](https://github.wpilib.org/allwpilib/docs/beta/cpp/classwpi_1_1_timed_robot.html)

Source:
[Java](https://github.com/wpilibsuite/allwpilib/blob/v2027.0.0-alpha-6/wpilibj/src/main/java/org/wpilib/framework/TimedRobot.java)
- [C++](https://github.com/wpilibsuite/allwpilib/blob/v2027.0.0-alpha-6/wpilibc/src/main/native/cpp/framework/TimedRobot.cpp)

The TimedRobot class is the base class recommended for most users. It provides control of the robot program through a collection of init(), periodic(), and exit() methods, which are called by WPILib during specific robot states (e.g. autonomous or teleoperated). During these calls, your code typically polls each input device and acts according to the data it receives. For instance, you would typically determine the position of the joystick and state of the joystick buttons on each call and act accordingly. The `TimedRobot` class also provides an example of retrieving autonomous routines through SendableChooser ([Java](https://github.wpilib.org/allwpilib/docs/beta/java/org/wpilib/smartdashboard/SendableChooser.html)/ [C++](https://github.wpilib.org/allwpilib/docs/beta/cpp/classwpi_1_1_sendable_chooser.html))

> **Note:** A `TimedRobot Skeleton` template is available that removes some informative comments and the autonomous example. You can use this if you're already familiar with `TimedRobot`. The example shown below is of `TimedRobot Skeleton`.

 :language: java
 :lines: 7-53
 :lineno-match:

 :language: c++
 :lines: 5-29
 :lineno-match:

Periodic methods are called every 20 ms by default. This can be changed by calling the superclass constructor with the new desired update rate.

```java
public Robot() {
  super(0.03); // Periodic methods will now be called every 30 ms.
}
```

```c++
Robot() : wpi::TimedRobot(30_ms) {}
```

### Timeslice Robot

Documentation:
[Java](https://github.wpilib.org/allwpilib/docs/beta/java/org/wpilib/framework/TimesliceRobot.html)
- [C++](https://github.wpilib.org/allwpilib/docs/beta/cpp/classwpi_1_1_timeslice_robot.html#details)

Source:
[Java](https://github.com/wpilibsuite/allwpilib/blob/v2027.0.0-alpha-6/wpilibj/src/main/java/org/wpilib/framework/TimesliceRobot.java)
- [C++](https://github.com/wpilibsuite/allwpilib/blob/v2027.0.0-alpha-6/wpilibc/src/main/native/cpp/framework/TimesliceRobot.cpp)

The TimesliceRobot class extends the TimedRobot framework to provide more control over the scheduling of periodic functions. It allows users to allocate specific time slices to different robot operations, running them sequentially within a defined period (typically shorter than TimedRobot's default 20ms). This class is recommended for users who need more precise timing control and consistent starting times for their robot's periodic functions.

TimesliceRobot provides the same init(), periodic(), and exit() methods as TimedRobot, but adds the ability to schedule additional periodic functions with custom allocations. This allows for more efficient use of processing time and can lead to improved performance which can make odometry and estimators more accurate and controller outputs change more consistently.

### RobotBase

Documentation:
[Java](https://github.wpilib.org/allwpilib/docs/beta/java/org/wpilib/framework/RobotBase.html)
- [C++](https://github.wpilib.org/allwpilib/docs/beta/cpp/classwpi_1_1_robot_base.html)

Source:
[Java](https://github.com/wpilibsuite/allwpilib/blob/v2027.0.0-alpha-6/wpilibj/src/main/java/org/wpilib/framework/RobotBase.java)
- [C++](https://github.com/wpilibsuite/allwpilib/blob/v2027.0.0-alpha-6/wpilibc/src/main/native/cppcs/RobotBase.cpp)

The RobotBase class is the most minimal base-class offered, and is generally not recommended for direct use. No robot control flow is handled for the user; everything must be written from scratch inside the startCompetition() method. The template by default showcases how to process the different operation modes (teleop, auto, etc).

> **Note:** A `RobotBase Skeleton` template is available that offers a blank `startCompetition()` method.

### Command Robot

The `Command Robot` framework adds to the basic functionality of a `Timed Robot` by automatically polling inputs and converting the raw input data into events. These events are tied to user code, which is executed when the event is triggered. For instance, when a button is pressed, code tied to the pressing of that button is automatically called and it is not necessary to poll or keep track of the state of that button directly. The `Command Robot` framework makes it easier to write compact easy-to-read code with complex behavior, but requires an additional up-front time investment from a programmer in order to understand how the Command Robot framework works.

Teams using `Command Robot` should see the Command-Based Programming Tutorial .

### Romi

Teams using a Romi should use the `Romi - Timed` or `Romi - Command Bot` template.

#### Romi - Timed

The `Romi - Timed` template provides a `RomiDrivetrain` class that exposes an `arcadeDrive(double xaxisSpeed, double zaxisRotate)` method. It's up to the user to feed this arcadeDrive function.

This class also provides functions for retrieving and resetting the Romi's onboard encoders.

#### Romi - Command Bot

The `Romi - Command Bot` template provides a `RomiDrivetrain` subsystem that exposes an `arcadeDrive(double xaxisSpeed, double zaxisRotate)` method. It's up to the user to feed this arcadeDrive function.

This subsystem also provides functions for retrieving and resetting the Romi's onboard encoders.

### Not Using a Base Class

If desired, users can omit a base class entirely and simply write their program in a main() method, as they would for any other program. This is *highly* discouraged - users should not "reinvent the wheel" when writing their robot code - but it is supported for those who wish to have absolute control over their program flow.

> **Warning:** Users should *not* modify the main() method of a robot program unless they are absolutely sure of what they are doing.

## Creating a New WPILib Project

Once we've decided on a base class, we can create our new robot project. Bring up the Visual Studio Code command palette with Ctrl+Shift+P. Then, type "WPILib" into the prompt. Since all WPILib commands start with "WPILib", this will bring up the list of WPILib-specific VS Code commands. Now, select the Create a new project command:

![](images/creating-robot-program/create-new-project.png)

This will bring up the "WPILIb New Project Creator"

![](images/creating-robot-program/new-project-creator.png)

The **Project Type** chooses between an empty template project of one of the base classes, or a WPILib example project . Additionally, a template exists for Command-based projects, which are built on the TimedRobot base class but include a number of additional features - this type of robot program is highly recommended for new teams.

After making the selections, click Next.

This will bring up the language and base selection window.

![](images/creating-robot-program/new-project-creator-language.png)

1. **Language**: This is the language (C++ or Java) that will be used for this project.
2. **Project Base**: This box is used to select the base class or example to generate the project from.

After making the selections, click Next.

This will bring up the Project and Configuration window.

![](images/creating-robot-program/new-project-creator-location.png)

1. **Base Folder**: This determines the folder in which the robot project will be located.
2. **Project Name**: The name of the robot project. This also specifies the name that the project folder will be given if the Create New Folder box is checked.
3. **Create a New Folder**: If this is checked, a new folder will be created to hold the project within the previously-specified folder. If it is *not* checked, the project will be located directly in the previously-specified folder. An error will be thrown if the folder is not empty and this is not checked.
4. **Team Number**: The team number for the project, which will be used for package names within the project and to locate the robot when deploying code.
5. **Enable Desktop Support**: Enables unit test and simulation support (see /docs/software/wpilib-tools/robot-simulation/introduction).

> **Warning:** Creating projects on OneDrive is not supported as OneDrive's caching interferes with the build system. Some Windows installations put the Documents and Desktop folders on OneDrive by default.

Once all the above have been configured, click Next.

This will bring up the Review and Create window.

![](images/creating-robot-program/new-project-creator-configured.png)

Double check all the settings and click Create Project. If anything is not correct, click Back and make the necessary corrections.

> **Note:** Any errors in project generation will appear in the bottom right-hand corner of the screen.

## Opening The New Project

After successfully creating your project, VS Code will give the option of opening the project as shown below. We can choose to do that now or later by typing Ctrl+K then Ctrl+O (or just Command+O on macOS) and select the folder where we saved our project.

![](images/importing-previous-project/opening-project.png)

Once opened we will see the project hierarchy on the left. Double clicking on the file will open that file in the editor.

![](images/creating-robot-program/opened-robot-project.png)

## C++ Configurations (C++ Only)

For C++ projects, there is one more step to set up IntelliSense. Whenever we open a project, we should get a pop-up in the bottom right corner asking to refresh C++ configurations. Click "Yes" to set up IntelliSense.

![](/docs/software/vscode-overview/images/importing-previous-project/cpp-configurations.png)
