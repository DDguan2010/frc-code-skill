# Digital Inputs - Software

> **Note:** This section covers digital inputs in software. For a hardware guide to digital inputs, see docs/hardware/sensors/digital-inputs-hardware:Digital Inputs - Hardware.

The Systemcore's Smart I/O supports up to 6 digital input channels.

Digital inputs read one of two states - "high" or "low." By default, the built-in ports on the RIO will read "low" due to internal pull-up resistors (for more information, see docs/hardware/sensors/digital-inputs-hardware:Digital Inputs - Hardware). Accordingly, digital inputs are most-commonly used with switches of some sort. Support for this usage is provided through the DigitalInput class ([Java](https://github.wpilib.org/allwpilib/docs/beta/java/org/wpilib/hardware/discrete/DigitalInput.html), [C++](https://github.wpilib.org/allwpilib/docs/beta/cpp/classwpi_1_1_digital_input.html)).

> **Warning:** The roboRIO had pull-up resistors instead of pull-down resistors, so the behavior of the Smart I/O ports is different from that of the roboRIO's digital input ports. This means that sensors designed for the roboRIO's digital input ports may different wiring for the Smart I/O ports.

## The DigitalInput class

A DigitalInput can be initialized as follows:

 :language: java
 :lines: 15-16

 :language: c++
 :lines: 21-22

### Reading the value of the DigitalInput

The state of the DigitalInput can be polled with the get method:

 :language: java
 :lines: 20-21

 :language: c++
 :lines: 15-17

## Creating a DigitalInput from an AnalogInput

> **Note:** Analog Triggers are not supported on Systemcore.

## Using DigitalInputs in code

As almost all switches on the robot will be used through a DigitalInput. This class is extremely important for effective robot control.

### Limiting the motion of a mechanism

Nearly all motorized mechanisms (such as arms and elevators) in FRC should be given some form of "limit switch" to prevent them from damaging themselves at the end of their range of motions. For an example of this, see /docs/software/hardware-apis/sensors/limit-switch.

### Homing a mechanism

Limit switches are very important for being able to "home" a mechanism with an encoder. For an example of this, see docs/software/hardware-apis/sensors/encoders-software:Homing a mechanism.
