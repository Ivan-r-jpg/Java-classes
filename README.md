# OOP in Java: Abstract Classes, Comparable Sorting, Inheritance, Polymorphism, Aggregation, Collections, Search, and JSON Persistence

A modular Java Maven console application modeling a clothing store inventory domain (`Clothes` and `Store`). The project demonstrates core Object-Oriented Programming principles—encapsulation, abstraction, inheritance, polymorphism, aggregation, and interface implementation (`Comparable`)—combined with `ArrayList` collections, wrapper classes (`Integer`), multi-criteria non-destructive search, deterministic sorting, a two-level interactive console menu, and JSON file persistence using **Gson**.

## Key Features
* **Abstract Base Class & 4-Subclass Hierarchy:** Abstract base class `Clothes` implementing `Comparable<Clothes>`, extended by four concrete subclasses (`Pants`, `Shirts`, `Dress`, `Jacket`) alongside a `Size` enumeration (`XS`–`XXL`).
* **Natural Ordering & Sorting (`Comparable<Clothes>`):**
  * `Clothes.compareTo(Clothes other)` provides deterministic, multi-level sorting: **brand** (case-insensitive) → **price** (`Double.compare`) → **size** (`Size` enum order) → **material** (case-insensitive), with explicit `null` validation (`NullPointerException`).
  * Dedicated menu option (`4`) sorts a defensive copy of the store's inventory via `Collections.sort(...)` and displays the ordered catalog without mutating the original internal collections in `Store`.
  * Gracefully handles empty lists, single-element lists, and multi-element collections across all concrete subclasses.
* **Aggregation & Inventory Management (`Store`):**
  * Dedicated container class `Store` (with validated `storeName` and `storeAddress`) that aggregates two synchronized collections: `ArrayList<Clothes>` for items and `ArrayList<Integer>` (wrapper class) for their respective stock quantities.
  * `addNewClothes(Clothes cl, int quantity)` validates input parameters, appends unique items, and automatically increments the stock quantity when an identical item already exists in the catalog.
  * Getters (`getClothesList()`, `getQuantities()`) return defensive copies to protect internal collections from external mutation.
* **Defensive Programming & Validation:** Dedicated setter validation with `IllegalArgumentException` checks, copy constructors, and overridden `toString()` / `equals(Object o)` methods across all domain classes.
* **Two-Level Console Menu:** Interactive CLI in `Main` operating through the `Store` interface, featuring a 5-option main menu (Search, Create, Display Store Inventory, Display Sorted Inventory, Exit), dedicated submenus for searching and creating instances of the four concrete subclasses (using a private static `Base` input container), and input error handling.
* **Collection Search:**
  * Dedicated search submenu (`printSubMenu`) delegating queries to `Store` instance methods: `searchByBrand(String)` (case-insensitive), `searchBySize(Size)`, and `searchByPriceRange(double, double)`.
  * Implemented using standard loops without `Stream API`, `var`, or `goto`.
  * Preserves the original `ArrayList` intact (no sorting, deletion, or mutation during search) and validates user input (empty strings, invalid sizes, non-numeric or inverted price ranges).
* **JSON File Persistence (`input.json`):**
  * Automatically loads saved objects from `input.json` on startup via `FileManager` and populates the `Store` through `addNewClothes(...)`; persists the updated inventory on exit using `store.getClothesList()`.
  * Preserves exact concrete subclass types (`Pants`, `Shirts`, `Dress`, `Jacket`) during serialization and deserialization using a `"type"` discriminator field (`JsonParser`, `toJsonTree`, `fromJson`).
  * Validates deserialized records through copy constructors and gracefully skips corrupted, unknown, or invalid entries without interrupting the load process.
  * Uses explicit `UTF-8` encoding (`StandardCharsets.UTF_8`) and `try-with-resources`.
* **Quality Assurance:** Automated JUnit 5 unit tests (covering abstraction, the `Clothes` hierarchy, polymorphism, `Comparable` / `Collections.sort` edge cases, and `Store` aggregation/search logic), SpotBugs static analysis, Javadoc documentation, and GitHub Actions CI (`Java CI with Maven`).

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
 ┃ ┃       ┣ 📜 Size.java
 ┃ ┃       ┗ 📜 Store.java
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
```
