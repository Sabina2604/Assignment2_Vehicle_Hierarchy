# Assignment 2 - Vehicle Management System

## 1. Project Overview

In this assignment, I created a Vehicle Management System using Java.
The program creates different types of vehicles, assigns drivers to them
and displays information about each vehicle.

I used inheritance, abstraction, encapsulation, aggregation and polymorphism.

## 2. Class Hierarchy

### Vehicle
Vehicle is an abstract superclass that contains common fields and methods
for all vehicles.

Fields:
- brand
- year
- driver

Methods:
- startEngine()
- stopEngine()
- displayInfo()
- setDriver()
- displayDriver()

### Car
Car extends Vehicle and has two additional fields:
- doors
- fuelType

### Motorcycle
Motorcycle extends Vehicle and has one additional field:
- hasSidecar

### Truck
Truck extends Vehicle and has two additional fields:
- capacity
- numAxles

### ElectricCar (Bonus)
ElectricCar extends Car and has an additional field:
- batteryCapacity

This class demonstrates multi-level inheritance because ElectricCar
inherits from Car directly and from Vehicle indirectly.

### Driver
The Driver class contains two fields:
- name
- licenseNumber

The displayDriverInfo() method displays driver information.

### Main
The Main class creates vehicle and driver objects, assigns drivers
to vehicles and stores all vehicles in one array.

I used a for-each loop to call methods for each vehicle.

## 3. OOP Principles

### Inheritance
I used the extends keyword to inherit common fields and methods
from the Vehicle class.

### Abstraction
I created an abstract Vehicle class with two abstract methods:
startEngine() and stopEngine().

Each vehicle type provides its own implementation of these methods.

### Method Overriding
I used @Override to give each vehicle its own engine messages.

In ElectricCar, I also used super.displayInfo() to display the brand
and year before displaying the battery capacity.

### Encapsulation
I used private fields to control access to data.
For example, I used setDriver() to assign a driver to a vehicle.

### Aggregation
One driver can be assigned to multiple vehicles.
For example, Amir is assigned to both Toyota and Kawasaki.

### Polymorphism
I stored different types of vehicles in one Vehicle array.
The same method call produces different results depending on
the type of vehicle.

### Access Modifiers
- private - accessible inside the same class.
- protected - accessible in the same package and in subclasses.
- public - accessible from other classes.

## 4. UML Class Diagram

![UML Diagram](docs/Screenshots/img.png)

## 5. How to Compile and Run

Open the terminal in the project folder.

Compile:

```bash
cd src
javac *.java
```

Run:

```bash
java Main
```

## 6. Screenshots and Testing

### First Run

The program displays information about three vehicles and their drivers.

![First Run](docs/screenshots/firstRun.png)

### Null Handling Test

I tested the program without assigning a driver to all vehicle.
The program displayed "No driver assigned." and continued working.

![Null Test](docs/screenshots/null-test.png)

### ElectricCar Test

I added ElectricCar to the vehicle array to demonstrate
multi-level inheritance and method overriding.

![Electric Car](docs/screenshots/electric_car.png)

## 7. Reflection

In this assignment, I learned how inheritance helps to avoid
repeating the same code in different classes. For example,
I created common fields and methods in Vehicle and reused them
in its subclasses. Method overriding helped me create different
engine messages for each vehicle.

At first, I had difficulty understanding abstract classes and
the difference between private and protected access modifiers.
I also learned how to use super to call the parent constructor
and how to work with an array of different objects.