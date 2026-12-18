
# Vehicle Management System

**Student:** Baktiyarova Aruzhan  
**Group:** SE-2533  
**Assignment 2:** Inheritance and Abstraction

## 1. Project Overview

This project is a Java-based Vehicle Management System
that demonstrates object-oriented programming principles,
including inheritance, abstraction, encapsulation,
polymorphism, and aggregation.

The system manages different types of vehicles and
their assigned drivers.

## 2. Class Hierarchy

- Vehicle: Abstract superclass containing common fields
  and methods.
- Car: Subclass with doors and fuelType fields.
- Motorcycle: Subclass with a hasSidecar field.
- Truck: Subclass with capacity and numAxles fields.
- Driver: Represents a driver with a name and
  license number.
- Main: Creates objects and processes the vehicle array.

## 3. OOP Principles

### Inheritance

Car, Motorcycle, and Truck extend the Vehicle class
and reuse its common fields and methods.

### Abstraction

Vehicle is an abstract class containing abstract
methods startEngine() and stopEngine(), as well as
the concrete method displayInfo().

### Method Overriding

Each subclass provides its own implementation of
startEngine() and stopEngine().

### Encapsulation

Private fields protect object data from direct access.
Protected fields allow access according to Java's
protected access rules.

### Aggregation and Composition

The Vehicle class contains a Driver reference,
representing a HAS-A relationship.

Drivers are created independently and can be assigned
to multiple vehicles, demonstrating aggregation.

Strict composition differs from aggregation because
the contained object's lifecycle depends on its owner.

### Polymorphism

A Vehicle array stores Car, Motorcycle, and Truck
objects. Overridden methods are executed according
to the actual object type.

## 4. Access Modifiers

- public: Accessible from other classes.
- private: Accessible within the declaring class.
- protected: Accessible within the same package
  and by subclasses according to Java access rules.
- default: Accessible within the same package.

## 5. Compilation and Execution

Run the following commands from the project root:

```bash
javac -d out src/*.java
java -cp out Main
```


## 6. Screenshots

Program output:

![Program Output](docs/screenshots/output.png)

## 7. Reflection

Inheritance simplified the project by allowing
different vehicle classes to reuse common fields
and methods from the Vehicle superclass.
Method overriding allowed each vehicle type to
provide its own engine behavior.

One challenge was understanding the difference
between protected and default access modifiers.
This project also helped me understand abstract
classes, constructor chaining, object relationships,
and polymorphism.


## 8. Testing

| Test | Result |
|---|---|
| Car engine methods | Passed |
| Motorcycle engine methods | Passed |
| Truck engine methods | Passed |
| Constructor chaining | Passed |
| Driver assignment | Passed |
| Shared driver aggregation | Passed |
| Vehicle array processing | Passed |
| Loop execution | Passed |
