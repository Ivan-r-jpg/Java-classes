# OOP in Java: Inheritance, Polymorphism, Aggregation, Collections, Search, JSON & PostgreSQL (JDBC) Persistence

A modular Java Maven console application modeling a clothing store inventory domain (`Clothes` and `Store`). The project demonstrates core Object-Oriented Programming principles—encapsulation, inheritance, polymorphism, and aggregation—combined with `ArrayList` collections, wrapper classes (`Integer`), multi-criteria non-destructive search, a two-level interactive console menu, JSON file persistence using **Gson**, and relational database persistence in **PostgreSQL** via **JDBC**.

## Key Features
- **5-Class Inheritance Hierarchy:** Base class `Clothes` extended by four specialized subclasses (`Pants`, `Shirts`, `Dress`, `Jacket`) alongside a `Size` enumeration (`XS`–`XXL`).
- **Aggregation & Inventory Management (`Store`):**
  - Dedicated container class `Store` (with validated `storeName` and `storeAddress`) that aggregates two synchronized collections: `ArrayList<Clothes>` for items and `ArrayList<Integer>` (wrapper class) for their respective stock quantities.
  - `addNewClothes(Clothes cl, int quantity)` validates input parameters, appends unique items, and automatically increments the stock quantity when an identical item already exists in the catalog.
  - Getters (`getClothesList()`, `getQuantities()`) return defensive copies to protect internal collections from external mutation.
- **Defensive Programming & Validation:** Dedicated setter validation with `IllegalArgumentException` checks, copy constructors, and overridden `toString()` / `equals(Object o)` methods across all domain classes.
- **Two-Level Console Menu:** Interactive CLI in `Main` operating through the `Store` interface, featuring a main menu (Search, Create, Display Store Inventory, Exit), dedicated submenus for searching and creating instances of all five classes, and input error handling.
- **Collection Search:**
  - Dedicated search submenu (`printSubMenu`) delegating queries to `Store` instance methods: `searchByBrand(String)` (case-insensitive), `searchBySize(Size)`, and `searchByPriceRange(double, double)`.
  - Implemented using standard loops without `Stream API`, `var`, or `goto`.
  - Preserves the original `ArrayList` intact (no sorting, deletion, or mutation during search) and validates user input (empty strings, invalid sizes, non-numeric or inverted price ranges).
- **JSON File Persistence (`input.json`):**
  - Automatically loads saved objects from `input.json` on startup via `FileManager` and populates the `Store` through `addNewClothes(...)`; persists the updated inventory on exit using `store.getClothesList()`.
  - Preserves exact subclass types during serialization and deserialization using a `"type"` discriminator field (`JsonParser`, `toJsonTree`, `fromJson`).
  - Validates deserialized records through copy constructors and gracefully skips corrupted or invalid entries without interrupting the load process.
  - Uses explicit `UTF-8` encoding (`StandardCharsets.UTF_8`) and `try-with-resources`.
- **PostgreSQL Database Persistence (`JDBC`):**
  - Connects to a local PostgreSQL database (`clothes_db`) using `DatabaseManager` and external configuration loaded from `db.properties` (passed via command-line argument `args[0]`).
  - Stores the entire 5-class hierarchy in a single `clothes` table (`schema.sql`) using `INTEGER GENERATED ALWAYS AS IDENTITY`, `NUMERIC(15, 2)` for monetary/measurement fields, and named `CHECK` constraints (`pk_clothes`, `ch_clothes_*`).
  - Uses parameterized `PreparedStatement` queries (preventing SQL injection), `instanceof` type mapping, explicit `java.sql.Types` for `NULL` subclass columns, and `try-with-resources` for automatic JDBC resource cleanup.
  - Supports one-time initial seeding (`seedIfEmpty` / `isTableEmpty`) from `input.json` so subsequent application restarts do not create duplicate database records.
- **Quality Assurance:** Automated JUnit 5 unit tests (covering the `Clothes` hierarchy, polymorphism, and `Store` aggregation/search logic), SpotBugs static analysis, Javadoc documentation, and GitHub Actions CI (`Java CI with Maven`).

## Tech Stack
- **Java:** JDK 21
- **Build Tool:** Apache Maven
- **Database:** PostgreSQL (`org.postgresql:postgresql` `42.7.13`)
- **JSON Serialization:** Google Gson (`2.9.0`)
- **Testing & Analysis:** JUnit 5, SpotBugs

## Database Setup & Running
1. Create a PostgreSQL database named `clothes_db` and execute `schema.sql` to create the `clothes` table.
2. Configure your connection credentials in `db.properties`:
   ```properties
   db.url=jdbc:postgresql://localhost:5432/clothes_db
   db.user=postgres
   db.password=your_password
   ```
3. Run `Main` passing the path to the configuration file as a program argument:
   ```text
   db.properties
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
 ┃ ┃ ┗ 📂 java
 ┃ ┃   ┗ 📂 org
 ┃ ┃     ┗ 📂 example
 ┃ ┃       ┣ 📜 Clothes.java
 ┃ ┃       ┣ 📜 DatabaseManager.java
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
 ┣ 📜 db.properties
 ┣ 📜 input.json
 ┣ 📜 pom.xml
 ┗ 📜 schema.sql
```