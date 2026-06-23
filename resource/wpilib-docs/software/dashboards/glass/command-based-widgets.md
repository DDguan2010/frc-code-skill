# Widgets for the Command-Based Framework

Glass also has several widgets that are specific to the command-based framework . These include widgets to schedule commands, view actively running commands on a specific subsystem, or view the state of the command scheduler .

## Command Selector Widget

The Command Selector widget allows you to start and cancel a specific instance of a command (sent over NetworkTables) from Glass. For example, you can create an instance of `MyCommand` and send it to SmartDashboard:

```java
MyCommand command = new MyCommand(...);
SmartDashboard.putData("My Command", command);
```

```c++
#include <frc/smartdashboard/SmartDashboard.h>
...
MyCommand command{...};
wpi::SmartDashboard::PutData("My Command", &command);
```

```python
from wpilib import SmartDashboard
command = MyCommand(...)
SmartDashboard.putData("My Command", command)
```

![](images/command-selector.png)

The widget has two states. When the command is not running, a Run button will appear -- clicking it will schedule the command. When the command is running, a Cancel button, accompanied by Running... text, will appear (as shown above). This will cancel the command.

## Subsystem Widget

The Subsystem widget can be used to see the default command and the currently scheduled command on a specific subsystem. If you are using the `SubsystemBase` base class, your subsystem will be automatically sent to NetworkTables over LiveWindow. To view this widget, look under the LiveWindow main table name in the NetworkTables menu.

![](images/subsystem.png)

## Command Scheduler Widget

The Command Scheduler widget allows you to see all currently scheduled commands. In addition, any of these commands can be canceled from the GUI.

![](images/scheduler.png)

The `CommandScheduler` instance is automatically sent to NetworkTables over LiveWindow. To view this widget, look under the LiveWindow main table name in the NetworkTables menu.
