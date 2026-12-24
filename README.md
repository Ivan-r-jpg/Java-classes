# OOP in Java: Abstract Classes, Interfaces (`Identifiable`, `Comparable`, `Comparator`), UUID Identification, Lambda Expressions, Inheritance, Polymorphism, Aggregation, Custom Exceptions, Logging, Collections CRUD, Search, and JSON Persistence

A modular Java Maven console application modeling a clothing store inventory domain (`Clothes` and `Store`). The project demonstrates core Object-Oriented Programming principles—encapsulation, abstraction, inheritance, polymorphism, aggregation, deep copying, lambda expressions, and interface implementation (`Identifiable`, `Comparable`, and `Comparator`)—combined with stable `UUID` object identification, custom `RuntimeException` handling, file-based logging via **SLF4J + Logback**, `ArrayList` collections, wrapper classes (`Integer`), encapsulated collection modification (`update`) and deletion (`delete`), multi-criteria non-destructive search, deterministic natural and custom sorting, a two-level interactive console menu, and JSON file persistence using **Gson**.

## Key Features
* **Abstract Base Class & 4-Subclass Hierarchy:** Abstract base class `Clothes` implementing `Comparable<Clothes>` and `Identifiable`, extended by four concrete subclasses (`Pants`, `Shirts`, `Dress`, `Jacket`) alongside a `Size` enumeration (`XS`–`XXL`). Declares an abstract `copy()` method overridden polymorphically by every subclass via copy constructors for safe deep copying.
* **Stable UUID Identification (`Identifiable`):**
  * Custom `Identifiable` interface defining the `UUID getUuid()` contract.
  * Every `Clothes` instance automatically receives a unique `java.util.UUID` (`UUID.randomUUID()`) upon creation; copy constructors and `copy()` preserve existing UUIDs (or generate a new one if `null`, ensuring compatibility with legacy JSON records).
  * `toString()` displays the object's UUID in full output, and `toShortString()` provides a concise representation (`ClassName: Brand | UUID: ...`).
* **Natural Ordering (`Comparable<Clothes>`):**
  * `Clothes.compareTo(Clothes other)` provides deterministic, multi-level natural ordering: **brand** (case-insensitive) → **price** (`Double.compare`) → **size** (`Size` enum order) → **material** (case-insensitive), with explicit `null` validation (`NullPointerException`).
* **Multi-Criteria Sorting (`Comparator<Clothes>` & Lambda Expressions):**
  * Dedicated sorting submenu (`printSortSubMenu`) under menu option `6`, allowing users to sort a defensive deep copy of the store's inventory by **brand** (A–Z, case-insensitive), **price** (ascending), or **size** (`XS`–`XXL`), or return to the main menu (`0`).
  * Each sorting criterion is implemented using a **lambda expression** for the functional interface `Comparator<Clothes>` (strictly without `Stream API`, `var`, or `goto`) and executed via `Collections.sort(list, comparator)` without mutating the original collections in `Store`.
  * Gracefully handles empty lists, single-element lists, and multi-element collections across all concrete subclasses.
* **Aggregation, Encapsulation & Collection CRUD (`Store`):**
  * Dedicated container class `Store` (with validated `storeName` and `storeAddress`) that aggregates two synchronized collections: `ArrayList<Clothes>` for items and `ArrayList<Integer>` (wrapper class) for their respective stock quantities.
  * `addNewClothes(Clothes cl, int quantity)` validates input parameters (throwing `InvalidFieldValueException` for `null` items or non-positive quantities), appends unique items, and automatically increments the stock quantity when an identical item already exists in the catalog.
  * `update(Clothes oldObject, Clothes newObject)` locates an existing item via `equals()`, replaces it with the updated instance while synchronizing `quantities`, returns `false` if an argument is `null`, and throws `ObjectNotFoundException` if the store is empty or the item is not found.
  * `delete(Clothes object)` locates an item via `equals()`, removes both the item and its corresponding entry from `quantities`, returns `false` for `null`, and throws `ObjectNotFoundException` if the store is empty or the item is missing.
  * Getters (`getClothesList()`, `getQuantities()`) and search methods return defensive deep copies (via `item.copy()`) so external code cannot mutate internal collections or stored objects directly.
* **Custom Exception Handling & Validation:**
  * Dedicated unchecked (`RuntimeException`) exception hierarchy tailored to the domain:
    * `InvalidFieldValueException` — thrown by setters and validation routines across `Clothes`, its subclasses, `Store`, and `FileManager` when invalid, empty, negative, or unknown values are provided.
    * `ObjectNotFoundException` — thrown by `Store.update(...)` and `Store.delete(...)` when the target item cannot be found in the inventory.
    * `NotJSONObjectException` — thrown by `FileManager.parseElement(...)` when an array entry in JSON is not a valid JSON object.
  * Combined with copy constructors, polymorphic `copy()`, and overridden `toString()` / `equals(Object o)` methods across all domain classes.
* **File-Based Logging (`SLF4J` & `Logback`):**
  * Configured via `src/main/resources/logback.xml` using a UTF-8 `FileAppender` writing timestamped entries (`INFO`, `WARN`, `ERROR`) to `logs/app.log` without cluttering the interactive console UI.
  * Tracks application lifecycle events (startup and shutdown), successful CRUD operations with item type and `UUID`, JSON file load/save results, and caught validation, lookup, or I/O errors across `Main` and `FileManager`.
* **Two-Level Console Menu:** Interactive CLI in `Main` operating strictly through the `Store` API, featuring a 7-option main menu (**Search**, **Create**, **Modify**, **Delete**, **Display Store Inventory**, **Sort & Display Inventory**, **Exit**) and structured `try-catch` error handling with logging:
  * **Creation Submenu:** Instantiates any of the four concrete subclasses using a private static `Base` input container, handling `InvalidFieldValueException`, `NumberFormatException`, `IllegalArgumentException`, and `NullPointerException`.
  * **Modification Submenu (`printUpdateMenu`):** Looks up a target item by UUID, displays a dynamic attribute menu covering shared base fields (`updateBase`: brand, size, price, material, quantity) and subclass-specific attributes (`updateSpecific`), applies edits to a `copy()` draft, delegates replacement to `store.update(...)` with `ObjectNotFoundException` and `InvalidFieldValueException` handling, and logs the outcome.
  * **Deletion Flow (`printDelete`):** Looks up a target item by UUID, handles empty collections and invalid/missing UUIDs, prompts for explicit confirmation (`так / ні` via `readYesNo`), delegates removal to `store.delete(...)` inside a `try-catch` block for `ObjectNotFoundException`, and logs the result.
* **Collection Search:**
  * Dedicated search submenu (`printSubMenu`) delegating queries to `Store` instance methods: `searchByUUID(UUID)`, `searchByBrand(String)` (case-insensitive), `searchBySize(Size)`, and `searchByPriceRange(double, double)`.
  * Implemented using standard loops without `Stream API`, `var`, or `goto`.
  * Preserves the original `ArrayList` intact (no sorting, deletion, or mutation during search) and validates user input (empty strings, invalid UUID format via `UUID.fromString`, invalid sizes, non-numeric or inverted price ranges).
* **JSON File Persistence (`input.json`):**
  * Automatically loads saved objects from `input.json` on startup via `FileManager` and populates the `Store` through `addNewClothes(...)`; persists the updated inventory on exit using `store.getClothesList()`.
  * Preserves exact concrete subclass types (`Pants`, `Shirts`, `Dress`, `Jacket`) and their UUIDs during serialization and deserialization using a `"type"` discriminator field (`JsonParser`, `toJsonTree`, `fromJson`).
  * Delegates per-record validation to `parseElement(JsonElement)` and copy constructors, gracefully catching `NotJSONObjectException`, `InvalidFieldValueException`, `JsonSyntaxException`, and `NullPointerException` to skip corrupted records while logging warnings.
  * Uses explicit `UTF-8` encoding (`StandardCharsets.UTF_8`) and `try-with-resources`.
* **Quality Assurance:** Automated JUnit 5 unit tests in `ProgramTests` (covering abstraction, polymorphic `copy()`, `Identifiable` / UUID generation and search, the `Clothes` hierarchy, `Comparable` / `Comparator` lambda sorting edge cases, `Store` aggregation/search/deep-copy encapsulation, and `update` / `delete` scenarios) and `StoreExceptionTests` (verifying custom exceptions `ObjectNotFoundException`, `InvalidFieldValueException`, and `NotJSONObjectException` via `assertThrows()`), SpotBugs static analysis, Javadoc documentation, and GitHub Actions CI (`Java CI with Maven`).

## Tech Stack
* **Java:** JDK 21
* **Build Tool:** Apache Maven
* **JSON Serialization:** Google Gson (`2.9.0`)
* **Logging:** SLF4J & Logback (`logback-classic` `1.6.10`)
* **Testing & Analysis:** JUnit 5 (`junit-jupiter-api` `6.1.3`), SpotBugs (`4.10.5.0`)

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
 ┃ ┃ ┃     ┣ 📜 InvalidFieldValueException.java
 ┃ ┃ ┃     ┣ 📜 Jacket.java
 ┃ ┃ ┃     ┣ 📜 Main.java
 ┃ ┃ ┃     ┣ 📜 NotJSONObjectException.java
 ┃ ┃ ┃     ┣ 📜 ObjectNotFoundException.java
 ┃ ┃ ┃     ┣ 📜 Pants.java
 ┃ ┃ ┃     ┣ 📜 Shirts.java
 ┃ ┃ ┃     ┣ 📜 Size.java
 ┃ ┃ ┃     ┗ 📜 Store.java
 ┃ ┃ ┗ 📂 resources
 ┃ ┃   ┗ 📜 logback.xml
 ┃ ┗ 📂 test
 ┃   ┗ 📂 java
 ┃     ┗ 📂 org
 ┃       ┗ 📂 example
 ┃         ┣ 📜 ProgramTests.java
 ┃         ┗ 📜 StoreExceptionTests.java
 ┣ 📜 .gitignore
 ┣ 📜 LICENSE
 ┣ 📜 README.md
 ┣ 📜 input.json
 ┗ 📜 pom.xml
```