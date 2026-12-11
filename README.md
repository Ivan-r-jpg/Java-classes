# OOP in Java: Inheritance, Polymorphism, Collections, and JSON Persistence

A modular Java Maven console application modeling a clothing inventory domain (`Clothes`). The project demonstrates core Object-Oriented Programming principles—encapsulation, inheritance, polymorphism—combined with `ArrayList` collections, a two-level interactive console menu, and JSON file persistence using **Gson**.

## Key Features
* **5-Class Inheritance Hierarchy:** Base class `Clothes` extended by four specialized subclasses (`Pants`, `Shirts`, `Dress`, `Jacket`) alongside a `Size` enumeration (`XS`–`XXL`).
* **Defensive Programming & Validation:** Dedicated setter validation with `IllegalArgumentException` checks, copy constructors, and overridden `toString()` / `equals(Object o)` methods across all classes.
* **Polymorphic Collection:** All objects are stored in a single `List<Clothes>` (`ArrayList`) and processed polymorphically via base-class references.
* **Two-Level Console Menu:** Interactive CLI with a dedicated creation submenu for all five classes, input error handling, and the ability to return to the main menu.
* **JSON File Persistence (`input.json`):**
  * Automatically loads saved objects from `input.json` on startup and persists the current collection on exit via `FileManager`.
  * Preserves exact subclass types during serialization and deserialization using a `"type"` discriminator field (`JsonParser`, `toJsonTree`, `fromJson`).
  * Validates deserialized records through copy constructors and gracefully skips corrupted or invalid entries without interrupting the load process.
  * Uses explicit `UTF-8` encoding (`StandardCharsets.UTF_8`) and `try-with-resources`.
* **Quality Assurance:** Automated JUnit 5 unit tests, SpotBugs static analysis, Javadoc documentation, and GitHub Actions CI (`Java CI with Maven`).

## Tech Stack
* **Java:** JDK 21
* **Build Tool:** Apache Maven
* **JSON Serialization:** Google Gson (`2.9.0`)
* **Testing & Analysis:** JUnit 5, SpotBugs

## Project Structure
The project follows the standard Maven architecture:
```text
📦 Java-classes
 ┣ 📂 .github
 ┃ ┗ 📂 workflows
 ┣ 📂 Javadoc
 ┣ 📂 src
 ┃ ┣ 📂 main
 ┃ ┃ ┗ 📂 java
 ┃ ┃   ┗ 📂 org
 ┃ ┃     ┗ 📂 example
 ┃ ┃       ┣ 📜 Clothes.java
 ┃ ┃       ┣ 📜 Dress.java
 ┃ ┃       ┣ 📜 FileManager.java
 ┃ ┃       ┣ 📜 Jacket.java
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
 ┣ 📜 LICENSE
 ┣ 📜 README.md
 ┣ 📜 input.json
 ┗ 📜 pom.xml