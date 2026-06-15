# Library Management System (Java)

A console-based library management system written in Java, built to demonstrate
the four pillars of object-oriented programming: **encapsulation, abstraction,
inheritance and polymorphism**.

## What it does

- Manage a catalogue of books and a set of library users.
- Borrow and return books from an interactive text menu.
- Different user types have different borrowing limits, modelled with
  inheritance.

## Object-oriented design

```
User (abstract)          ← abstraction; defines getUserType()
 ├─ Student  (max 3 books)   ← inheritance + polymorphism
 └─ Staff    (higher limit)
Book                     ← encapsulated fields with accessors
Library                  ← aggregates books/users, borrow/return logic
Transaction              ← records a borrow/return event
LMS                      ← entry point + menu loop
```

`User` is an abstract base class; `Student` and `Staff` extend it and override
`getUserType()`, so the `Library` works against the `User` abstraction rather
than concrete types.

## Estimated original development period

2024–2025 (university coursework — OOP module).

## Current status

🟢 **Working.** Compiles and runs on a standard JDK (verified on JDK 21).

## Run it

```bash
cd src
javac *.java
java LMS
```

## Recommended next steps

- Add persistence (save/load the catalogue to a file or SQLite).
- Replace `main`-method testing with JUnit tests for borrow/return rules.
- Add input validation and a simple JavaFX/Swing front end.
