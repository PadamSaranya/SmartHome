# SmartHome

Smart Home Automation System
A simple Java console-based project that demonstrates object-oriented programming (OOP) concepts through a smart home device system.
Project Overview
The application models three smart home devices:
- SmartLight – represents a smart light.
- SmartFan – represents a smart fan.
- SmartAC – represents a smart air conditioner.
Each device has a name and provides its own operation. The Main class creates the devices, stores them using the common SmartDevice type, and demonstrates polymorphism by calling their operations.
Technologies Used
- Java
- Java OOP concepts
- Command-line execution
Project Structure
SmartHome/
├── Adjustable.java
├── Main.java
├── SmartAC.java
├── SmartDevice.java
├── SmartFan.java
├── SmartLight.java
└── Switchable.java
OOP Concepts Demonstrated
1. Abstraction
SmartDevice is an abstract class. It stores the common device name and declares the abstract operate() method, which each device implements in its own way.
2. Inheritance
SmartLight, SmartFan, and SmartAC extend SmartDevice and inherit its device-name functionality.
3. Interfaces
- Switchable defines turnOn() and turnOff() operations.
- Adjustable defines an adjust() operation.
The fan and AC implement both interfaces. The light implements Switchable.
4. Polymorphism
In Main.java, objects of different device classes are assigned to SmartDevice references and stored in a SmartDevice[] array. Calling operate() on each reference executes the implementation belonging to the actual object.
5. Encapsulation
The deviceName field in SmartDevice is declared private and accessed through the public getDeviceName() method.
6. Type Casting
The main program casts the SmartDevice reference for the fan to SmartFan so it can call the fan-specific methods turnOn(), adjust(), and turnOff().
How to Run
Make sure the Java JDK is installed and that javac and java are available from your terminal.
1. Open a terminal in the directory that contains the SmartHome folder.
2. Compile the Java source files:
   javac SmartHome/*.java
3. Run the application:
   java SmartHome.Main
Sample Output
Living Room Light
Controlling smart light
----------------
Bedroom Fan
Controlling smart fan
----------------
Hall AC
Controlling smart AC
----------------
Fan is ON
Fan speed adjusted
Fan is OFF
Learning Objective
This project is intended as a beginner-level example of how abstract classes, inheritance, interfaces, encapsulation, polymorphism, and type casting work together in a Java application.
