# Assignment 2: Vehicle Management System

## Project Overview
A console-based Java application demonstrating Object-Oriented Programming principles: inheritance, abstraction, method overriding, composition, and aggregation.

## Class Hierarchy
- **Vehicle (abstract superclass):** Holds `brand`, `year`, and a `Driver` reference; defines abstract `startEngine()`/`stopEngine()` and concrete `displayInfo()` and `displayDriverInfo()`.
- **Car, Motorcycle, Truck (subclasses):** Extend `Vehicle`, chain constructors via `super(brand, year)`, and override engine/info behavior.
- **Driver:** Encapsulates `name` and `licenseNumber` with `displayDriverInfo()`.
- **Access modifiers:** `protected` for `brand`/`year` so subclasses can read them directly, `private` for subclass-specific fields and `driver` to preserve encapsulation.

## Compile and Run
```bash
cd src
javac *.java
java Main
