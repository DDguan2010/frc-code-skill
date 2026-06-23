# The Field2d Widget

Glass supports displaying your robot's position on the field using the Field2d widget. An instance of the `Field2d` class should be created, sent over NetworkTables, and updated periodically with the latest robot pose in your robot code.

## Sending Robot Pose from User Code

To send your robot's position (usually obtained by odometry or a pose estimator), a `Field2d` instance must be created in robot code and sent over NetworkTables. The instance must then be updated periodically with the latest robot pose.

```java
private final Field2d m_field = new Field2d();
// Do this in either robot or subsystem init
SmartDashboard.putData("Field", m_field);
// Do this in either robot periodic or subsystem periodic
m_field.setRobotPose(m_odometry.getPoseMeters());
```

```c++
#include <frc/smartdashboard/Field2d.h>
#include <frc/smartdashboard/SmartDashboard.h>
wpi::Field2d m_field;
// Do this in either robot or subsystem init
wpi::SmartDashboard::PutData("Field", &m_field);
// Do this in either robot periodic or subsystem periodic
m_field.SetRobotPose(m_odometry.GetPose());
```

```python
from wpilib import SmartDashboard, Field2d
self.field = Field2d()
# Do this in either robot or subsystem init
SmartDashboard.putData("Field", self.field)
# Do this in either robot periodic or subsystem periodic
self.field.setRobotPose(self.odometry.getPose())
```

## Sending Trajectories to Field2d

Visualizing your trajectory is a great debugging step for verifying that your trajectories are created as intended. Trajectories can be easily visualized in Field2d using the `setTrajectory()`/`SetTrajectory()` functions.

 :language: java
 :lines: 44-61
 :lineno-match:

 :language: c++
 :lines: 18-30
 :lineno-match:

 :language: python
 :lines: 19,26-39,46-53

## Viewing Trajectories with Glass

The sent trajectory can be viewed with Glass through the dropdown NetworkTables -> SmartDashboard -> Field2d.

![](images/sent-trajectory.png)

> **Note:** The above example which uses the RamseteController ([Java](https://github.com/wpilibsuite/allwpilib/blob/a610379965680a8f9214d5f0db3a8e1bc20d4712/wpilibjExamples/src/main/java/edu/wpi/first/wpilibj/examples/ramsetecontroller/Robot.java) / [C++](https://github.com/wpilibsuite/allwpilib/blob/a610379965680a8f9214d5f0db3a8e1bc20d4712/wpilibcExamples/src/main/cpp/examples/RamseteController/cpp/Robot.cpp) / [Python](https://github.com/robotpy/examples/tree/2024.0.0b4/RamseteController)) will not show the sent trajectory until autonomous is enabled at least once.

## Viewing the Robot Pose in Glass

After sending the `Field2d` instance over NetworkTables, the Field2d widget can be added to Glass by selecting NetworkTables in the menu bar, choosing the table name that the instance was sent over, and then clicking on the Field button.

![](images/select-field2d.png)

Once the widget appears, you can resize and place it on the Glass workspace as you desire. Right-clicking the top of the widget will allow you to customize the name of the widget, select a custom field image, select a custom robot image, and choose the dimensions of the field and robot.

## Selecting Field Image

You can choose from an existing field layout using the Image drop-down. Or you can select a custom file by setting the Image to `Custom` and selecting Choose JSON/image.... You can choose to either select an image file or a PathWeaver JSON file as long as the image file is in the same directory. Choosing the JSON file will automatically import the correct location of the field in the image and the correct size of the field.

> **Note:** You can retrieve the latest field image and JSON files from [here](https://github.com/wpilibsuite/allwpilib/tree/v2027.0.0-alpha-6/fields/src/main/native/resources/org/wpilib/fields).

![](images/field2d-options.png)

## Modifying Pose Style

Poses can be customized in a plethora of ways by right clicking on the Field2d menu bar. Examples of customization are: line width, line weight, style, arrow width, arrow weight, color, etc.

![](images/line-options.png)

One usage of customizing the pose style is converting the previously shown `traj` pose object to a line, rather than a list of poses. Click on the Style dropdown box and select Line. You should notice an immediate change in how the trajectory looks.

![](images/changing-style-line.png)

Now, uncheck the Arrows checkbox. This will cause our trajectory to look like a nice and fluid line!

![](images/unchecked-arrow-trajectory.png)

## Viewing Pose Data with AdvantageScope

AdvantageScope is an alternative option for viewing pose data from a `Field2d` object, including data recorded to a log file using WPILib data logs . Both 2D and 3D visualizations are supported. See the documentation for the [odometry](https://docs.advantagescope.org/tab-reference/odometry) and [3D field](https://docs.advantagescope.org/tab-reference/3d-field) tabs for more details.

![](images/advantagescope-field2d.png)
