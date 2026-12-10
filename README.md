# OOP in Java: Inheritance, Polymorphism, and Collections (ArrayList)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)
![JUnit5](https://img.shields.io/badge/JUnit5-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)

This repository contains a Java console application demonstrating Object-Oriented Programming (OOP) principles, including encapsulation, inheritance, polymorphism, collections (`ArrayList`), copy constructors, enumerations (`enum`), exception handling, unit testing with JUnit 5, and project management with Maven.

## Author Information
- **Student:** Ivan Orekhov
- **Group:** IN-41/1
- **University:** Sumy State University (SumDU)

## Goals and Objectives
Develop and extend a console application for the `Clothes` domain area, implementing:
1. Field encapsulation, validation, and exception handling (`IllegalArgumentException`, `NullPointerException`).
2. Class hierarchy design using inheritance (`Clothes` as the base class; `Pants` and `Shirts` as derived classes).
3. Polymorphism by overriding `toString()` and `equals()` methods (using `super` and `Objects.equals()`) and processing derived objects through base class references.
4. Storing objects of both base and derived types in a single `ArrayList<Clothes>` collection.
5. Copy constructors for creating independent object copies across the class hierarchy.
6. Fixed sets of values using a dedicated `Size` enumeration (`enum`).
7. Fault-tolerant console menu using `Scanner`, `try-catch` blocks, and `while` loops.
8. Complete Javadoc documentation and automated unit testing with JUnit 5.

## Main Features
- **`Clothes` (Base Class):** Represents a general clothing item with fields for `brand` (`String`), `material`, `size` (`Size`), `price`, and `quantity`. Includes default, parameterized, and copy constructors, as well as overridden `toString()` and `equals()` methods.
- **`Pants` (Derived Class):** Extends `Clothes` by adding `length` and `fit` fields with validation, constructors calling `super(...)`, and overridden `toString()` and `equals()` methods.
- **`Shirts` (Derived Class):** Extends `Clothes` by adding `sleeveType` and `hasCollar` fields with validation, constructors calling `super(...)`, and overridden `toString()` and `equals()` methods.
- **`Size` enum:** Defines a fixed set of valid clothing sizes (`XS`, `S`, `M`, `L`, `XL`, `XXL`).
- **Polymorphism & Collections:** All created instances (`Clothes`, `Pants`, `Shirts`) are stored in a single `List<Clothes>` (`ArrayList`) and displayed polymorphically through base-type references.
- **Strict Validation:** All setters validate input parameters (preventing `null`, empty strings, and invalid numbers) and throw descriptive `IllegalArgumentException` messages.
- **Interactive Console Menu (`Main`):** Provides separate options to create `Clothes`, `Pants`, and `Shirts` objects, display all stored items, and gracefully handles invalid user input.
- **Unit Tests (`ProgramTests`):** JUnit 5 test suite covering base and derived class constructors, setter/constructor validation exceptions, object equality, copy constructor behavior, and polymorphic output in `ArrayList`.

## Project Structure
The project follows the standard Maven architecture:
```text
📦 oop-work
 ┣ 📂 src
 ┃ ┣ 📂 main
 ┃ ┃ ┗ 📂 java
 ┃ ┃   ┗ 📂 org
 ┃ ┃     ┗ 📂 example
 ┃ ┃       ┣ 📜 Clothes.java
 ┃ ┃       ┣ 📜 Main.java
 ┃ ┃       ┣ 📜 Pants.java
 ┃ ┃       ┣ 📜 Shirts.java
 ┃ ┃       ┗ 📜 Size.java
 ┃ ┗ 📂 test
 ┃   ┗ 📂 java
 ┃     ┗ 📂 org
 ┃       ┗ 📂 example
 ┃         ┗ 📜 ProgramTests.java
 ┣ 📜 .gitignore
 ┗ 📜 pom.xml