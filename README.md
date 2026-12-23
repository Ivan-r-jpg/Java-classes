# OOP in Java: Abstract Classes, Interfaces (`Identifiable`, `Comparable`, `Comparator`), UUID Identification, JavaFX GUI, Lambda Expressions, Inheritance, Polymorphism, Aggregation, Collections, Search, and JSON Persistence

A modular Java Maven console and **JavaFX GUI** application modeling a clothing store inventory domain (`Clothes` and `Store`). The project demonstrates core Object-Oriented Programming principles—encapsulation, abstraction, inheritance, polymorphism, aggregation, lambda expressions, and interface implementation (`Identifiable`, `Comparable`, and `Comparator`)—combined with stable `UUID` object identification, `ArrayList` collections, wrapper classes (`Integer`), multi-criteria non-destructive search, deterministic natural and custom sorting, a two-level interactive console menu, a **JavaFX 21 / FXML graphical user interface**, and JSON file persistence using **Gson**.

## Key Features
* **Abstract Base Class & 4-Subclass Hierarchy:** Abstract base class `Clothes` implementing `Comparable<Clothes>` and `Identifiable`, extended by four concrete subclasses (`Pants`, `Shirts`, `Dress`, `Jacket`) alongside a `Size` enumeration (`XS`–`XXL`).
* **Stable UUID Identification (`Identifiable`):**
  * Custom `Identifiable` interface defining the `UUID getUuid()` contract.
  * Every `Clothes` instance automatically receives a unique `java.util.UUID` (`UUID.randomUUID()`) upon creation; copy constructors preserve existing UUIDs (or generate a new one if `null`, ensuring compatibility with legacy JSON records).
  * `toString()` displays the object's UUID in full output, and `toShortString()` provides a concise representation (`ClassName: Brand | UUID: ...`).
* **JavaFX GUI (`MainApp`, `StoreController`, `store-view.fxml`):**
  * Desktop interface built with **JavaFX 21** and **FXML** (`src/main/resources/store-view.fxml`), launched via `MainApp extends Application`.
  * **Inventory Loading & Short Display:** Automatically loads existing items from `input.json` on startup via `FileManager.loadFromJson(...)` and displays them in a `ListView` using `toShortString()`. Selecting an item in the list automatically populates the UUID search field.
  * **Item Creation Form:** Allows adding new objects (`Pants`, `Shirts`, `Dress`, `Jacket`) via `ComboBox` selectors (type and `Size`) and `TextField` inputs (brand, material, price, quantity) with input validation, automatic UUID assignment, live `ListView` refresh, and automatic saving back to `input.json`.
  * **UUID Search Panel:** Accepts a UUID string, validates its format (`UUID.fromString`), queries `Store.searchByUUID(UUID)`, and displays full object details (`toString()`) in a read-only `TextArea`—or shows clear error / not-found messages without crashing.
* **Natural Ordering (`Comparable<Clothes>`):**
  * `Clothes.compareTo(Clothes other)` provides deterministic, multi-level natural ordering: **brand** (case-insensitive) → **price** (`Double.compare`) → **size** (`Size` enum order) → **material** (case-insensitive), with explicit `null` validation (`NullPointerException`).
* **Multi-Criteria Sorting (`Comparator<Clothes>` & Lambda Expressions):**
  * Dedicated sorting submenu (`printSortSubMenu`) under menu option `4`, allowing users to sort a defensive copy of the store's inventory by **brand** (A–Z, case-insensitive), **price** (ascending), or **size** (`XS`–`XXL`), or return to the main menu (`0`).
  * Each sorting criterion is implemented using a **lambda expression** for the functional interface `Comparator<Clothes>` (strictly without `Stream API`, `var`, or `goto`) and executed via `Collections.sort(list, comparator)` without mutating the original collections in `Store`.
  * Gracefully handles empty lists, single-element lists, and multi-element collections across all concrete subclasses.
* **Aggregation & Inventory Management (`Store`):**
  * Dedicated container class `Store` (with validated `storeName` and `storeAddress`) that aggregates two synchronized collections: `ArrayList<Clothes>` for items and `ArrayList<Integer>` (wrapper class) for their respective stock quantities.
  * `addNewClothes(Clothes cl, int quantity)` validates input parameters, appends unique items, and automatically increments the stock quantity when an identical item already exists in the catalog.
  * Getters (`getClothesList()`, `getQuantities()`) return defensive copies to protect internal collections from external mutation.
* **Defensive Programming & Validation:** Dedicated setter validation with `IllegalArgumentException` checks, copy constructors, and overridden `toString()` / `equals(Object o)` methods across all domain classes.
* **Two-Level Console Menu:** Interactive CLI in `Main` operating through the `Store` interface, featuring a 5-option main menu (Search, Create, Display Store Inventory, Sort & Display Inventory, Exit), dedicated submenus for searching, sorting, and creating instances of the four concrete subclasses (using a private static `Base` input container), and input error handling.
* **Collection Search:**
  * Dedicated search submenu (`printSubMenu`) delegating queries to `Store` instance methods: `searchByUUID(UUID)`, `searchByBrand(String)` (case-insensitive), `searchBySize(Size)`, and `searchByPriceRange(double, double)`.
  * Implemented using standard loops without `Stream API`, `var`, or `goto`.
  * Preserves the original `ArrayList` intact (no sorting, deletion, or mutation during search) and validates user input (empty strings, invalid UUID format via `UUID.fromString`, invalid sizes, non-numeric or inverted price ranges).
* **JSON File Persistence (`input.json`):**
  * Automatically loads saved objects from `input.json` on startup via `FileManager` and populates the `Store` through `addNewClothes(...)`; persists the updated inventory on exit (CLI) or immediately upon adding an item (GUI) using `store.getClothesList()`.
  * Preserves exact concrete subclass types (`Pants`, `Shirts`, `Dress`, `Jacket`) and their UUIDs during serialization and deserialization using a `"type"` discriminator field (`JsonParser`, `toJsonTree`, `fromJson`).
  * Validates deserialized records through copy constructors and gracefully skips corrupted, unknown, or invalid entries without interrupting the load process.
  * Uses explicit `UTF-8` encoding (`StandardCharsets.UTF_8`) and `try-with-resources`.
* **Quality Assurance:** Automated JUnit 5 unit tests (covering abstraction, `Identifiable` / UUID generation and search, the `Clothes` hierarchy, polymorphism, `Comparable` / `Comparator` lambda sorting edge cases, and `Store` aggregation/search logic), SpotBugs static analysis, Javadoc documentation, and GitHub Actions CI (`Java CI with Maven`).

## Tech Stack
* **Java:** JDK 21
* **GUI Framework:** JavaFX 21 (`javafx-controls`, `javafx-fxml`) & Scene Builder
* **Build Tool:** Apache Maven (with `javafx-maven-plugin`)
* **JSON Serialization:** Google Gson (`2.9.0`)
* **Testing & Analysis:** JUnit 5, SpotBugs

## Running the Application
* **Launch JavaFX GUI:**
  ```bash
  mvn clean javafx:run
  ```
* **Run Console Application:** Execute `org.example.Main` from your IDE or via Maven.
* **Run Unit Tests:**
  ```bash
  mvn test
  ```

## Project Structure
The project follows the standard Maven architecture:
```text
📦 Java-classes
 ┣ 📂 .github
 ┃ ┗ 📂 workflows
 ┣ 📂 Javadoc
 ┣ 📂 src
 ┃ ┣ 📂 main
 ┃ ┃ ┣ 📂 java
 ┃ ┃ ┃ ┗ 📂 org
 ┃ ┃ ┃   ┗ 📂 example
 ┃ ┃ ┃     ┣ 📜 Clothes.java
 ┃ ┃ ┃     ┣ 📜 Dress.java
 ┃ ┃ ┃     ┣ 📜 FileManager.java
 ┃ ┃ ┃     ┣ 📜 Identifiable.java
 ┃ ┃ ┃     ┣ 📜 Jacket.java
 ┃ ┃ ┃     ┣ 📜 Main.java
 ┃ ┃ ┃     ┣ 📜 MainApp.java
 ┃ ┃ ┃     ┣ 📜 Pants.java
 ┃ ┃ ┃     ┣ 📜 Shirts.java
 ┃ ┃ ┃     ┣ 📜 Size.java
 ┃ ┃ ┃     ┣ 📜 Store.java
 ┃ ┃ ┃     ┗ 📜 StoreController.java
 ┃ ┃ ┗ 📂 resources
 ┃ ┃   ┗ 📜 store-view.fxml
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