# Pneumatics Control Module

![](/docs/controls-overviews/images/control-system-hardware/pneumatics-control-module.png)

The Pneumatics Control Module (PCM) is a CAN-based device that provides complete control over the compressor and up to 8 solenoids per module. The PCM is integrated into WPILib through a series of classes that make it simple to use.

The closed loop control of the Compressor and Pressure switch is handled by the Compressor class ([Java](https://github.wpilib.org/allwpilib/docs/beta/java/org/wpilib/hardware/pneumatic/Compressor.html), [C++](https://github.wpilib.org/allwpilib/docs/beta/cpp/classwpi_1_1_compressor.html), :external:py:class:`Python <wpilib.Compressor>`), and the Solenoids are handled by the Solenoid ([Java](https://github.wpilib.org/allwpilib/docs/beta/java/org/wpilib/hardware/pneumatic/Solenoid.html), [C++](https://github.wpilib.org/allwpilib/docs/beta/cpp/classwpi_1_1_solenoid.html), :external:py:class:`Python <wpilib.Solenoid>`) and DoubleSolenoid ([Java](https://github.wpilib.org/allwpilib/docs/beta/java/org/wpilib/hardware/pneumatic/DoubleSolenoid.html), [C++](https://github.wpilib.org/allwpilib/docs/beta/cpp/classwpi_1_1_double_solenoid.html), :external:py:class:`Python <wpilib.DoubleSolenoid>`) classes.

An additional PCM module can be used where the module's corresponding solenoids are differentiated by the module number in the constructors of the Solenoid and Compressor classes.

For more information on controlling the compressor, see Operating a Compressor for Pneumatics .

For more information on controlling solenoids, see Operating Pneumatic Cylinders .
