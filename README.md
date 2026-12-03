# Library Management – Advanced OOP Final Project

Java 17 + JUnit 5 domain model for a small library. There is no `main` method; the code runs only through the tests.

## Run the tests
```
mvn test
```

## Structure
| Package | Contents |
|---|---|
| `model.item` | `LibraryItem` (abstract) → `Book`, `Dvd`, `Magazine` – each defines its own loan period |
| `model.patron` | `Patron`, `PatronPolicy` (Strategy) → `StudentPolicy`, `FacultyPolicy` |
| `model.loan` | `Loan` – due date, overdue days, return |
| `factory` | `LibraryItemFactory` (Factory) |
| `repository` | Repository interfaces + in-memory implementations |
| `service` | `Library` (operations), `FineCalculator` |
| `exception` | `LibraryException` and its subclasses |

## Rules
| Item | Loan period | | Patron | Borrow limit | Daily fine |
|---|---|---|---|---|---|
| Book | 21 days | | Student | 3 | 1.00 |
| DVD | 7 days | | Faculty | 10 | 0.50 |
| Magazine | 14 days | | | | |
