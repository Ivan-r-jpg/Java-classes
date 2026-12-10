# OOP in Java: Classes, Static Members, Aggregation, and Enums

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)
![JUnit5](https://img.shields.io/badge/JUnit5-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)

This repository contains a Java console application demonstrating Object-Oriented Programming (OOP) principles, including encapsulation, static class members, copy constructors, aggregation, enumerations (`enum`), exception handling, unit testing with JUnit 5, and project management with Maven.

## Author Information
- **Student:** Ivan Orekhov
- **Group:** IN-41/1
- **University:** Sumy State University (SumDU)

## Goals and Objectives
Develop and extend a console application for the `Clothes` domain area, implementing:
1. Field encapsulation, validation, and exception handling (`IllegalArgumentException`, `NullPointerException`).
2. Overriding `toString()` and `equals()` methods with null-safe comparisons (`Objects.equals()`).
3. Copy constructor for creating independent object copies.
4. Static counter (`objectsCount`) and static getter (`getObjectsCount()`) to track the number of created `Clothes` instances.
5. Class aggregation via a separate `Brand` class.
6. Fixed sets of values using a dedicated `Size` enumeration (`enum`).
7. Fault-tolerant console menu using `Scanner`, `try-catch` blocks, and `while` loops.
8. Complete Javadoc documentation and automated unit testing with JUnit 5.

## Main Features
- **`Clothes` class:** Represents a clothing item with fields for `brand` (`Brand`), `material`, `size` (`Size`), `price`, and `quantity`. Includes default, parameterized, and copy constructors, as well as a static object counter.
- **`Brand` class (Aggregation):** Independent class storing the brand's `name` and `country`, aggregated into `Clothes`.
- **`Size` enum:** Defines a fixed set of valid clothing sizes (`XS`, `S`, `M`, `L`, `XL`, `XXL`).
- **Strict validation:** All setters validate input parameters (preventing `null`, empty strings, and negative numbers) and throw descriptive `IllegalArgumentException` messages.
- **Interactive console menu (`Main`):** Allows creating new `Clothes` objects, viewing all created items, checking the total number of created instances via `Clothes.getObjectsCount()`, and gracefully handles invalid user input.
- **Unit Tests (`ProgramTests`):** JUnit 5 test suite covering constructor/setter validation, object equality, copy constructor behavior, and static counter increments.

## Project Structure
The project follows the standard Maven architecture:
```text
📦 oop-work
 ┣ 📂 src
 ┃ ┣ 📂 main
 ┃ ┃ ┗ 📂 java
 ┃ ┃   ┗ 📂 org
 ┃ ┃     ┗ 📂 example
 ┃ ┃       ┣ 📜 Brand.java
 ┃ ┃       ┣ 📜 Clothes.java
 ┃ ┃       ┣ 📜 Main.java
 ┃ ┃       ┗ 📜 Size.java
 ┃ ┗ 📂 test
 ┃   ┗ 📂 java
 ┃     ┗ 📂 org
 ┃       ┗ 📂 example
 ┃         ┗ 📜 ProgramTests.java
 ┣ 📜 .gitignore
 ┗ 📜 pom.xml
