# Assignment 2: Vehicle Management System

## A. Project Overview
This project is a console-based Vehicle Management System developed in Java. It manages different types of vehicles (`Car`, `Motorcycle`, `Truck`) and connects them with drivers (`Driver`).

The program demonstrates core Object-Oriented Programming (OOP) principles:
- **Abstraction:** `Vehicle` is an abstract class defining common fields and abstract engine methods.
- **Inheritance:** `Car`, `Motorcycle`, and `Truck` extend `Vehicle` and reuse its shared properties.
- **Composition and Aggregation:** Each `Vehicle` holds a reference to a `Driver` object, and one `Driver` can be assigned to multiple vehicles.

## B. Class Hierarchy
- **`Vehicle` (Abstract Superclass):** Contains `protected` fields `brand`, `year`, and `driver`, a constructor, getter/setter for `driver`, abstract methods `startEngine()` and `stopEngine()`, and a concrete method `displayInfo()`.
- **`Car` (Subclass):** Adds `private` fields `doors` and `fuelType`, calls `super(brand, year)`, and overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.
- **`Motorcycle` (Subclass):** Adds a `private` field `hasSidecar`, calls `super(brand, year)`, and overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.
- **`Truck` (Subclass):** Adds `private` fields `capacity` and `numAxles`, calls `super(brand, year)`, and overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.
- **`Driver`:** Stores `private` fields `name` and `licenseNumber` and provides `displayDriverInfo()`.
- **`Main`:** Creates vehicle and driver objects, assigns drivers, stores vehicles in a `Vehicle[]` array, and loops through them to invoke methods safely with `null` checks.

### Access Modifiers Used
- `protected` is used in `Vehicle` so subclasses can directly access shared fields like `brand` and `year`.
- `private` is used in subclasses and `Driver` to encapsulate specific fields and protect them from direct external modification.

## C. Instructions to Compile and Run
Open a terminal in the project root directory and run:

```bash
cd src
javac *.java
java Main
```

## D. Screenshots
![Program Output](docs/screenshots/output.png)

## E. Reflection
Using inheritance simplified the design because shared attributes (`brand`, `year`, `driver`) and the base `displayInfo()` method are written once in the abstract `Vehicle` class instead of being duplicated across `Car`, `Motorcycle`, and `Truck`. Method overriding made it easy to customize `startEngine()`, `stopEngine()`, and `displayInfo()` for each vehicle type while processing all of them uniformly through a single `Vehicle[]` array.

One challenge was choosing the right access modifiers and handling references safely. Using `protected` fields allowed subclasses to read `brand` and `year` directly, while keeping `private` fields in `Driver` and subclasses maintained encapsulation. Checking for `null` references before calling methods on `Vehicle` or `Driver` prevented `NullPointerException` errors during array iteration.