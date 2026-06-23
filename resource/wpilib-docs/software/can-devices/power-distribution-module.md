# Power Distribution Module

The CTRE Power Distribution Panel (PDP) and Rev Power Distribution Hub (PDH) can use their CAN connectivity to communicate a wealth of status information regarding the robot's power use to the roboRIO, for use in user code. This has the capability to report current temperature, the bus voltage, the total robot current draw, the total robot energy use, and the individual current draw of each device power channel. This data can be used for a number of advanced control techniques, such as motor torque limiting and brownout avoidance.

## Creating a Power Distribution Object

To use the either Power Distribution module, create an instance of the PowerDistribution class ([Java](https://github.wpilib.org/allwpilib/docs/beta/java/org/wpilib/hardware/power/PowerDistribution.html), [C++](https://github.wpilib.org/allwpilib/docs/beta/cpp/classwpi_1_1_power_distribution.html), :external:py:class:`Python <wpilib.PowerDistribution>`). With no arguments, the Power Distribution object will be detected, and must use CAN ID of 0 for CTRE or 1 for REV. If the CAN ID is non-default, additional constructors are available to specify the CAN ID and type.

```java
PowerDistribution examplePD = new PowerDistribution();
PowerDistribution examplePD = new PowerDistribution(0, ModuleType.kCTRE);
PowerDistribution examplePD = new PowerDistribution(1, ModuleType.kRev);
```

```c++
PowerDistribution examplePD{};
PowerDistribution examplePD{0, wpi::PowerDistribution::ModuleType::kCTRE};
PowerDistribution examplePD{1, wpi::PowerDistribution::ModuleType::kRev};
```

```python
from wpilib import PowerDistribution
examplePD = PowerDistribution()
examplePD = PowerDistribution(0, PowerDistribution.ModuleType.kCTRE)
examplePD = PowerDistribution(1, PowerDistribution.ModuleType.kRev)
```

Note: it is not necessary to create a PowerDistribution object unless you need to read values from it. The board will work and supply power on all the channels even if the object is never created.

## Reading the Bus Voltage

 :language: java
 :lines: 31-34

 :language: c++
 :lines: 28-31

 :language: python
 :lines: 35-38

Monitoring the bus voltage can be useful for (among other things) detecting when the robot is near a brownout, so that action can be taken to avoid brownout in a controlled manner. See the roboRIO Brownouts document for more information.

## Reading the Temperature

 :language: java
 :lines: 36-38

 :language: c++
 :lines: 33-35

 :language: python
 :lines: 40-42

Monitoring the temperature can be useful for detecting if the robot has been drawing too much power and needs to be shut down for a while, or if there is a short or other wiring problem.

## Reading the Total Current, Power, and Energy

 :language: java
 :lines: 40-52

 :language: c++
 :lines: 37-49

 :language: python
 :lines: 44-56

Monitoring the total current, power, and energy can be useful for controlling how much power is being drawn from the battery, both for preventing brownouts and ensuring that mechanisms have sufficient power available to perform the actions required. Power is the bus voltage multiplied by the current with the units Watts. Energy is the power summed over time with units Joules.

## Reading Individual Channel Currents

The PDP/PDH also allows users to monitor the current drawn by the individual device power channels. You can read the current on any of the 16 PDP channels (0-15) or 24 PDH channels (0-23).

 :language: java
 :lines: 25-29

 :language: c++
 :lines: 22-26

 :language: python
 :lines: 29-33

Monitoring individual device current draws can be useful for detecting shorts or stalled motors.

## Using the Switchable Channel (PDH)

The REV PDH has one channel that can be switched on or off to control custom circuits.

```java
examplePD.setSwitchableChannel(true);
examplePD.setSwitchableChannel(false);
```

```c++
examplePD.SetSwitchableChannel(true);
examplePD.SetSwitchableChannel(false);
```

```python
examplePD.setSwitchableChannel(True)
examplePD.setSwitchableChannel(False)
```
