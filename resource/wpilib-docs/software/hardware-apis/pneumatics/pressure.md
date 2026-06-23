# Generating and Storing Pressure

Pressure is created using a pneumatic compressor and stored in pneumatic tanks. The compressor must be on the robot and powered by the robot's pneumatics module. The "Closed Loop" mode on the Compressor is enabled by default, and it is *not* recommended that teams change this setting. When closed loop control is enabled the pneumatic module will automatically turn the compressor on when the digital pressure switch is closed (below the pressure threshold) and turn it off when the pressure switch is open (~120PSI). When closed loop control is disabled the compressor will not be turned on. Using the `Compressor` ([Java](https://github.wpilib.org/allwpilib/docs/beta/java/org/wpilib/hardware/pneumatic/Compressor.html) / [C++](https://github.wpilib.org/allwpilib/docs/beta/cpp/classwpi_1_1_compressor.html)) class, users can query the status of the compressor. The state (currently on or off), pressure switch state, and compressor current can all be queried from the Compressor object, as shown by the following code from the Solenoid example project ([Java](https://github.com/wpilibsuite/allwpilib/tree/v2027.0.0-alpha-6/wpilibjExamples/src/main/java/org/wpilib/snippets/solenoid), [C++](https://github.com/wpilibsuite/allwpilib/tree/v2027.0.0-alpha-6/wpilibcExamples/src/main/cpp/snippets/Solenoid)):

> **Note:** The Compressor object is only needed if you want the ability to turn off the compressor, change the pressure sensor (PH only), or query compressor status.

Construct a `Compressor` object:

### REV Pneumatic Hub (PH)

### Java

 :sync: Java

 :language: java
 :lines: 39-40

### C++ (Header)

 :sync: C++ (Header)

 :language: c++
 :lines: 54-55
### CTRE Pneumatics Control Module (PCM)

### Java

 :sync: Java

 :language: java
 :lines: 26-27

### C++ (Header)

 :sync: C++ (Header)

 :language: c++
 :lines: 41-42

Querying compressor current and state:

### Java

 :sync: Java

 :language: java
 :lines: 67-68, 73-74, 79-81

### C++ (Source)

 :sync: C++ (Source)

 :language: c++
 :lines: 26-28, 31-32, 35-37

Enable/disable digital closed-loop compressor control (enabled by default):

### Java

 :sync: Java

 :language: java
 :lines: 54-55, 58-61

### C++ (Source)

 :sync: C++ (Source)

 :language: c++
 :lines: 12-13, 16-19

The Pneumatic Hub also has methods for enabling compressor control using the REV Analog Pressure Sensor:

### Java

 :sync: Java

 :language: java
 :lines: 120-124, 127-133

### C++ (Source)

 :sync: C++ (Source)

 :language: c++
 :lines: 76-81, 84-90

## Pressure Transducers

A pressure transducer is a sensor where analog voltage is proportial to the measured pressure.

### Pneumatic Hub

The Pneumatic Hub has analog inputs that may be used to read a pressure transducer using the Compressor class.

### Java

 :sync: Java

 :language: java
 :lines: 39-40
 :language: java
 :lines: 59-62

### C++ (Header)

 :sync: C++ (Header)

 :language: c++
 :lines: 54-55

### C++ (Source)

 :sync: C++ (Source)

 :language: c++
 :lines: 19-23

### roboRIO

A pressure transducer can be connected to the Analog Input ports on the roboRIO, and can be read by the `AnalogInput` or `AnalogPotentiometer` classes in WPILib.

### Java

 :sync: Java

 :language: java
 :lines: 16-24
 :language: java
 :lines: 40-41

### C++ (Header)

 :sync: C++ (Header)

 :language: c++
 :lines: 31-40

### C++ (Source)

 :sync: C++ (Source)

 :language: c++
 :lines: 24-26
