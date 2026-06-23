# Analog Potentiometers - Software

> **Note:** This section covers analog potentiometers in software. For a hardware guide to analog potentiometers, see docs/hardware/sensors/analog-potentiometers-hardware:Analog Potentiometers - Hardware.

Potentiometers are variable resistors that allow information about position to be converted into an analog voltage signal. This signal can be read by the roboRIO to control whatever device is attached to the potentiometer.

While it is possible to read information from a potentiometer directly with an analog-inputs-software, WPILib provides an AnalogPotentiometer class ([Java](https://github.wpilib.org/allwpilib/docs/beta/java/org/wpilib/hardware/rotation/AnalogPotentiometer.html), [C++](https://github.wpilib.org/allwpilib/docs/beta/cpp/classwpi_1_1_analog_potentiometer.html)) that handles re-scaling the values into meaningful units for the user. It is strongly encouraged to use this class.

In fact, the AnalogPotentiometer name is something of a misnomer - this class should be used for the vast majority of sensors that return their signal as a simple, linearly-scaled analog voltage.

## The AnalogPotentiometer class

> **Note:** The "full range" or "scale" parameters in the AnalogPotentiometer constructor are scale factors from a range of 0-1 to the actual range, *not* from 0-5. That is, they represent a native fractional scale, rather than a voltage scale.

An AnalogPotentiometer can be initialized as follows:

 :language: java
 :lines: 16-21

 :language: c++
 :lines: 23-27

### Customizing the underlying AnalogInput

If the user would like to apply custom settings to the underlying AnalogInput used by the AnalogPotentiometer, an alternative constructor may be used in which the AnalogInput is injected:

 :language: java
 :lines: 23-30

 :language: c++
 :lines: 29-35

### Reading values from the AnalogPotentiometer

The scaled value can be read by simply calling the get method:

 :language: java
 :lines: 39-40

 :language: c++
 :lines: 18-19

## Using AnalogPotentiometers in code

Analog sensors can be used in code much in the way other sensors that measure the same thing can be. If the analog sensor is a potentiometer measuring an arm angle, it can be used similarly to an encoder .

It is very important to keep in mind that actual, physical potentiometers generally have a limited range of motion. Safeguards should be present in both the physical mechanism and the code to ensure that the mechanism does not break the sensor by traveling past its maximum throw.
