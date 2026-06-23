# Commands v2 Programming

This sequence of articles serves as an introduction to and reference for the WPILib Commands v2 framework.

Commands v2 is the stable, production-ready command-based framework that supports Java, C++, and Python. It uses a declarative programming style with method chaining and lambda expressions to compose robot behaviors.

For a collection of example projects using Commands v2, see docs/software/examples-tutorials/wpilib-examples:Command-Based Examples.

## Contents

- [what-is-command-based](what-is-command-based.md)
- [commands](commands.md)
- [command-compositions](command-compositions.md)
- [subsystems](subsystems.md)
- [binding-commands-to-triggers](binding-commands-to-triggers.md)
- [structuring-command-based-project](structuring-command-based-project.md)
- [organizing-command-based](organizing-command-based.md)
- [command-scheduler](command-scheduler.md)
- [cpp-command-discussion](cpp-command-discussion.md)
- [pid-subsystems-commands](pid-subsystems-commands.md)
- [profile-subsystems-commands](profile-subsystems-commands.md)
- [profilepid-subsystems-commands](profilepid-subsystems-commands.md)

## Why Commands v2?

Commands v2 is recommended for:

- **Multi-language support**: Full support for Java, C++, and Python
- **Proven stability**: Battle-tested across thousands of FRC robots
- **Rich ecosystem**: Extensive examples, tutorials, and community resources
- **Team flexibility**: Works well for teams of all experience levels
- **Broad platform support**: Works on roboRIO, simulation, and coprocessors

## Passing Functions As Parameters

In order to provide a concise inline syntax, the command-based library often accepts functions as parameters of constructors, factories, and decorators. Fortunately, both Java and C++ offer users the ability to pass functions as objects :

### Method References (Java)

In Java, a reference to a function that can be passed as a parameter is called a method reference. The general syntax for a method reference is `object::method` or `Class::staticMethod`. Note that no method parameters are included, since the method *itself* is passed. The method is not being called - it is being passed to another piece of code (in this case, a command) so that *that* code can call it when needed. For further information on method references, see docs/software/basic-programming/functions-as-data:Method References.

### Lambda Expressions (Java)

While method references work well for passing a function that has already been written, often it is inconvenient/wasteful to write a function solely for the purpose of sending as a method reference, if that function will never be used elsewhere. To avoid this, Java also supports a feature called "lambda expressions." A lambda expression is an inline method definition - it allows a function to be defined *inside of a parameter list*. For specifics on how to write Java lambda expressions, see docs/software/basic-programming/functions-as-data:Lambda Expressions in Java.

### Lambda Expressions (C++)

> **Warning:** Due to complications in C++ semantics, capturing `this` in a C++ lambda can cause a null pointer exception if done from a component command of a command composition. Whenever possible, C++ users should capture relevant command members explicitly and by value. For more details, see [here](https://github.com/wpilibsuite/allwpilib/issues/3109).

C++ lacks a close equivalent to Java method references - pointers to member functions are generally not directly usable as parameters due to the presence of the implicit `this` parameter. However, C++ does offer lambda expressions - in addition, the lambda expressions offered by C++ are in many ways more powerful than those in Java. For specifics on how to write C++ lambda expressions, see docs/software/basic-programming/functions-as-data:Lambda Expressions in C++.
