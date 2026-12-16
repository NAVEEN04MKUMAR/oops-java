# Java OOP Concepts Reference

Small, runnable Java programs that each demonstrate one object-oriented programming concept, from constructors and `this`/`super` to SOLID principles, JDBC and a multithreaded order-book simulation.

![Java](https://img.shields.io/badge/Java-17-orange) ![JDBC](https://img.shields.io/badge/JDBC-MySQL-blue)

## Overview

I built this repository while learning Java OOP. Every file is a self-contained demo with a `main` method and a short Javadoc header that explains the concept. Helper types are static nested classes, so each file reads top to bottom and can be run on its own. Where a concept is about something that *does not compile* (overriding a `final` method, extending a `final` class, calling `fly()` on an ostrich), the forbidden line is shown as a comment along with the compiler error.

## Quick start (clone and run)

**Prerequisites:** a JDK 17 or newer ([Eclipse Temurin](https://adoptium.net/)); check with `javac -version`.
Only the JDBC demo needs more: [MySQL](https://dev.mysql.com/downloads/) and
[MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/). No build tool is required.

```bash
git clone https://github.com/NAVEEN04MKUMAR/oops-java.git
cd oops-java
```

Compile every file into `out/`:

```bash
javac -d out $(find src -name "*.java")                      # macOS / Linux / Git Bash
```

```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName   # Windows PowerShell
```

Run demos by fully qualified class name (same command in both shells):

```bash
java -cp out com.naveen.oop.polymorphism.DynamicBinding                # first line: "checking balance (static binding)"
java -cp out com.naveen.oop.solid.srp.SingleResponsibilityDemo Alice 87  # prints a report ending "grade: B"
java -cp out com.naveen.oop.concurrency.StockMarketSimulation          # a few rounds of order matching, ends "market closed"
```

Any other class from the [Topics](#topics) table runs the same way: take its path under `src/` and replace `/` with `.`.

**Open in an IDE**

- **Eclipse:** *File → Import → General → Existing Projects into Workspace*, select the repo folder
  (the `.project`/`.classpath` files are included), then *Run As → Java Application* on any class with `main`.
- **IntelliJ IDEA:** *File → Open* the repo folder, set the project SDK to 17 (*File → Project Structure*),
  and if needed right-click `src` → *Mark Directory as → Sources Root*. Use the green run icon next to `main`.
- **VS Code:** install the *Extension Pack for Java*, open the folder (it picks up the Eclipse project files)
  and click *Run* above `main`.

**JDBC demo (optional, needs MySQL).** Java does not read `.env` files; `.env.example` only lists the
variable names. Create the schema with `sql/merge-tables.sql`, then set the variables in your shell
(placeholders shown) and add the Connector/J jar to the classpath:

```bash
export DB_URL=jdbc:mysql://localhost:3306/oop_demo DB_USER=your-db-user DB_PASSWORD=your-db-password
java -cp "out:mysql-connector-j.jar" com.naveen.oop.jdbc.MergeTablesDemo   # macOS / Linux
java -cp "out;mysql-connector-j.jar" com.naveen.oop.jdbc.MergeTablesDemo   # Git Bash on Windows
```

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/oop_demo"; $env:DB_USER="your-db-user"; $env:DB_PASSWORD="your-db-password"
java -cp "out;mysql-connector-j.jar" com.naveen.oop.jdbc.MergeTablesDemo
```

**Troubleshooting**

- `Database settings missing. Set the environment variables DB_URL, DB_USER and DB_PASSWORD ...`: the JDBC demo
  was started without the variables above; every other demo works without them.
- `Database error: No suitable driver found for jdbc:mysql://...`: the Connector/J jar is not on the classpath
  (or the path to it is wrong).
- `Could not find or load main class`: run from the repo root, compile first, and use the full package name.
  With a jar on the classpath on Windows (PowerShell *and* Git Bash), separate entries with `;`, not `:`.
- Compile errors in `Downcasting.java` (pattern-matching `instanceof`) or `UnsupportedClassVersionError`:
  your JDK is older than 17 (`javac -version`, `java -version`).

For full details see [Getting started](#getting-started).

## Topics

All classes live under `src/com/naveen/oop/`.

| Topic | Demo | What it shows |
|---|---|---|
| Classes & objects | [`basics/ClassesAndObjects`](src/com/naveen/oop/basics/ClassesAndObjects.java) | Blueprint vs. instance; independent object state |
| Constructors | [`basics/Constructors`](src/com/naveen/oop/basics/Constructors.java) | Default, parameterized and copy constructors |
| `this` keyword | [`basics/ThisKeyword`](src/com/naveen/oop/basics/ThisKeyword.java) | `this.field`, `this(...)` chaining, passing `this` |
| Operators | [`basics/Operators`](src/com/naveen/oop/basics/Operators.java) | Arithmetic, relational, logical, ternary |
| Loops & recursion | [`basics/Loops`](src/com/naveen/oop/basics/Loops.java) | while, do-while, `for(;;)` + break, base case vs. `StackOverflowError` |
| Arrays | [`basics/UniqueElements`](src/com/naveen/oop/basics/UniqueElements.java) | Nested loops to find elements that occur once |
| Inner classes | [`basics/InnerClasses`](src/com/naveen/oop/basics/InnerClasses.java) | Static nested vs. inner class, `outer.new Inner()` |
| `hashCode` / `equals` | [`basics/HashCodeAndEquals`](src/com/naveen/oop/basics/HashCodeAndEquals.java) | The contract and its effect on `HashSet` |
| UUID | [`basics/UuidGenerator`](src/com/naveen/oop/basics/UuidGenerator.java) | `UUID.randomUUID()` for unique IDs |
| Inheritance | [`inheritance/InheritanceTypes`](src/com/naveen/oop/inheritance/InheritanceTypes.java) | Single, multilevel, hierarchical |
| `super(...)` | [`inheritance/SuperConstructorCalls`](src/com/naveen/oop/inheritance/SuperConstructorCalls.java) | Implicit `super()`, explicit `super()`, mandatory `super(args)` |
| `super.method()` | [`inheritance/SuperKeyword`](src/com/naveen/oop/inheritance/SuperKeyword.java) | Reusing parent constructors, `toString()` and methods |
| Overloading | [`polymorphism/MethodOverloading`](src/com/naveen/oop/polymorphism/MethodOverloading.java) | By number, type and order of parameters |
| Overriding | [`polymorphism/MethodOverriding`](src/com/naveen/oop/polymorphism/MethodOverriding.java) | `@Override`, one call and many implementations |
| Static vs. dynamic binding | [`polymorphism/DynamicBinding`](src/com/naveen/oop/polymorphism/DynamicBinding.java) | Compile-time vs. run-time method selection |
| Upcasting | [`polymorphism/Upcasting`](src/com/naveen/oop/polymorphism/Upcasting.java) | Child as parent type; what stays visible |
| Downcasting | [`polymorphism/Downcasting`](src/com/naveen/oop/polymorphism/Downcasting.java) | `instanceof`, pattern matching, `ClassCastException` |
| Interfaces | [`abstraction/InterfaceBasics`](src/com/naveen/oop/abstraction/InterfaceBasics.java) | Programming to an interface; same method in two interfaces |
| Abstract class vs. interface | [`abstraction/AbstractClassVsInterface`](src/com/naveen/oop/abstraction/AbstractClassVsInterface.java) | Core identity (abstract class) + capabilities (interfaces) |
| Default-method diamond | [`abstraction/DefaultMethodDiamond`](src/com/naveen/oop/abstraction/DefaultMethodDiamond.java) | Resolving conflicts with `A.super.method()` |
| Encapsulation | [`encapsulation/BankAccountEncapsulation`](src/com/naveen/oop/encapsulation/BankAccountEncapsulation.java) | Private state, validated mutators |
| `final` variable | [`immutability/FinalVariable`](src/com/naveen/oop/immutability/FinalVariable.java) | Final field, final reference to a mutable object, constants |
| `final` method | [`immutability/FinalMethod`](src/com/naveen/oop/immutability/FinalMethod.java) | Cannot be overridden |
| `final` class | [`immutability/FinalClass`](src/com/naveen/oop/immutability/FinalClass.java) | Cannot be extended; composition instead |
| Immutable class | [`immutability/ImmutableClass`](src/com/naveen/oop/immutability/ImmutableClass.java) | The recipe; "with" methods return new objects |
| Defensive copies | [`immutability/DefensiveCopy`](src/com/naveen/oop/immutability/DefensiveCopy.java) | Immutable class that holds a mutable object |
| Cohesion | [`design/Cohesion`](src/com/naveen/oop/design/Cohesion.java) | Low vs. high cohesion |
| Coupling | [`design/Coupling`](src/com/naveen/oop/design/Coupling.java) | Tight vs. loose coupling through an interface |
| Composition | [`design/Composition`](src/com/naveen/oop/design/Composition.java) | Has-a relationship, constructor injection |
| SOLID: S | [`solid/srp/SingleResponsibilityDemo`](src/com/naveen/oop/solid/srp/SingleResponsibilityDemo.java) | Data, rules and output in separate classes |
| SOLID: O | [`solid/ocp/OpenClosedPrinciple`](src/com/naveen/oop/solid/ocp/OpenClosedPrinciple.java) | New notification channels without editing the service |
| SOLID: L | [`solid/lsp/LiskovSubstitutionPrinciple`](src/com/naveen/oop/solid/lsp/LiskovSubstitutionPrinciple.java) | Bird/FlyingBird and Vehicle/EngineVehicle splits |
| SOLID: I | [`solid/isp/InterfaceSegregationPrinciple`](src/com/naveen/oop/solid/isp/InterfaceSegregationPrinciple.java) | Small role interfaces instead of one fat interface |
| JDBC | [`jdbc/MergeTablesDemo`](src/com/naveen/oop/jdbc/MergeTablesDemo.java) | Join two tables in Java with a `HashMap`, env-based config |
| Concurrency | [`concurrency/StockMarketSimulation`](src/com/naveen/oop/concurrency/StockMarketSimulation.java) | Order book with `PriorityBlockingQueue`s + a ticker thread |

## Project structure

```
oops-java/
├── src/
│   ├── module-info.java          # module com.naveen.oop (requires java.sql)
│   └── com/naveen/oop/
│       ├── basics/               # classes, constructors, this, loops, hashCode, ...
│       ├── inheritance/
│       ├── polymorphism/
│       ├── abstraction/
│       ├── encapsulation/
│       ├── immutability/         # final + immutable classes
│       ├── design/               # cohesion, coupling, composition
│       ├── solid/{srp,ocp,lsp,isp}/
│       ├── jdbc/
│       └── concurrency/
├── sql/merge-tables.sql          # schema + sample data for the JDBC demo
├── .env.example                  # DB_* variable names for the JDBC demo
└── .project / .classpath         # Eclipse project (Java 17)
```

## Getting started

**Prerequisites:** JDK 17 or newer. MySQL and [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/) only for the JDBC demo.

Compile everything into `out/` (ignored by git):

```bash
# bash / Git Bash / macOS / Linux
javac -d out $(find src -name "*.java")
```

```powershell
# Windows PowerShell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
```

Run any demo by its fully qualified class name:

```bash
java -cp out com.naveen.oop.polymorphism.DynamicBinding
java -cp out com.naveen.oop.concurrency.StockMarketSimulation
java -cp out com.naveen.oop.solid.srp.SingleResponsibilityDemo Alice 87
```

**Eclipse:** *File → Import → Existing Projects into Workspace* and select the repo folder. Any class with a `main` method can be run with *Run As → Java Application*.

### JDBC demo

`MergeTablesDemo` reads its connection settings from environment variables. If they are missing it prints a message and exits.

| Variable | Description | Example |
|---|---|---|
| `DB_URL` | JDBC connection URL | `jdbc:mysql://localhost:3306/oop_demo` |
| `DB_USER` | Database user | `your-db-user` |
| `DB_PASSWORD` | Database password | `your-db-password` |

```bash
mysql -u <user> -p < sql/merge-tables.sql      # create tables + sample rows
export DB_URL=jdbc:mysql://localhost:3306/oop_demo DB_USER=... DB_PASSWORD=...
java -cp "out:mysql-connector-j.jar" com.naveen.oop.jdbc.MergeTablesDemo   # use ';' instead of ':' on Windows
```

## What I learned

- **The four pillars in code:** encapsulation (private state behind validated methods), inheritance (constructor chaining and `super`), polymorphism (overloading is resolved at compile time, overriding at run time) and abstraction (when to pick an abstract class and when to pick an interface).
- **`final` vs. immutable:** a `final` reference can still point to a mutable object. A truly immutable class also needs private final fields, no setters and defensive copies.
- **`equals`/`hashCode` contract:** override both or hash-based collections break.
- **Design quality:** high cohesion, loose coupling and composition over inheritance, then SOLID (S, O, L, I) as concrete refactorings.
- **Practical Java:** keeping credentials out of source code, try-with-resources for JDBC, and threads that terminate cleanly (bounded loops, restoring the interrupt flag).

## Optimization ideas

**Build and tooling**
- Add a Maven or Gradle build (`src/main/java` layout, `maven.compiler.release` 17) so `mvn compile` / `gradle build`
  replaces the hand-written `javac` source lists and the MySQL Connector/J dependency is downloaded automatically
  instead of being a jar you place by hand.
- Add a GitHub Actions workflow that compiles every file on each push (`actions/setup-java` with Temurin 17)
  and runs the demos that need no database, failing on a non-zero exit code.

**Tests**
- Add JUnit 5 tests for the classes with real behaviour: `GradeCalculator` boundaries, `BankAccountEncapsulation`
  rejecting a negative opening balance, non-positive amounts and overdrafts, `ImmutableClass`/`DefensiveCopy` staying unchanged after the caller mutates
  its input, and `HashCodeAndEquals` objects behaving correctly in a `HashSet`.
- Test `OrderBook.processOrders()` directly (best bid meets best ask, unmatched orders stay open); pass a seeded
  `Random` into `StockPriceUpdater` so its output is reproducible in tests.

**JDBC demo**
- Let the database do the join (`SELECT p.mobile, p.name, s.address FROM primarytable p JOIN secondarytable s USING (mobile)`)
  and keep the `HashMap` version alongside it for comparison; with an index on the key (the primary keys here) MySQL
  returns only matching rows, so the whole of `primarytable` no longer has to be held in a map.
- Use a `PreparedStatement` as soon as a query takes user input, and a pooled `DataSource` (HikariCP) if the demo grows
  beyond a single connection.

**Concurrency demo**
- Model a trade execution price (the resting order's price) and quantities with partial fills, and replace the raw
  `Thread` with an `ExecutorService`/`ScheduledExecutorService` that is shut down cleanly.

**Docs**
- Add a short "expected output" block to each demo's Javadoc header (some already have it in comments), which can
  later become the assertion in its JUnit test.

## Possible improvements

- Add the Dependency Inversion Principle (the "D" in SOLID) as its own demo.
- Turn the expected output in comments into JUnit tests.
- Replace the in-memory join in the JDBC demo with a SQL `JOIN` and compare the two.

## Related

- [java-collection](https://github.com/NAVEEN04MKUMAR/java-collection): companion repository of Java Collections Framework demos.
