# Expense Tracker (Java)

A console-based personal expense tracker built with core Java and OOP principles.

## Features
- Add, view, search and delete expenses
- Category-wise and monthly summary (Java Streams)
- Data saved automatically to `expenses.csv` (File I/O)
- Input validation and error handling

## Concepts used
OOP (encapsulation, enums), Collections (List, Map), Streams & lambdas, File I/O (`java.nio`), `java.time`, exception handling.

## Run
```
cd src
javac *.java
java Main
```

## Structure
- `Expense` – model class
- `Category` – enum
- `ExpenseManager` – business logic
- `FileStorage` – CSV persistence
- `Main` – menu-driven UI
