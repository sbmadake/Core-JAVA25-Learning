# Lesson 22 – Capstone: Library Management System

Combine everything: OOP, enums, records, sealed types, collections, streams, exceptions, file I/O, `java.time`, and concurrency-safe design.

## Requirements
- Books (id, title, author, genre) and members (id, name)
- Borrow / return books with a 14-day loan; compute late fees (₹/day) when returned late
- Rules: a member can hold max 3 books; a book can't be borrowed twice
- Search by title/author; list overdue loans; report by genre
- Save the catalogue to a CSV file and load it back
- Custom exceptions for business-rule violations

## Run
```bash
java lessons/22-capstone-library-app/code/LibraryApp.java
```
The program runs a scripted scenario (no typing needed) and prints the results.

## Step by step – build it yourself first
1. Model `Book`, `Member`, `Loan` as **records**, `Genre` as an **enum**.
2. Write a `Library` class with `Map<String, Book>`, `Map<String, Member>` and `List<Loan>`.
3. Implement `borrow` and `giveBack` with rule checks and **custom exceptions**.
4. Add `search`, `overdue` and `countByGenre` using **streams**.
5. Add `saveCatalogue`/`loadCatalogue` with **`Files`**.
6. Use an injected `Clock` so you can test late fees deterministically.
7. Then compare with `LibraryApp.java`.

## Stretch goals
- Interactive menu with `Scanner`
- Reservations queue per book (`Deque`)
- Make `Library` thread-safe and test with virtual threads
- Port to Maven + JUnit tests (lesson 21)
- Replace CSV with a database via JDBC (next topic to explore)

## Summary
You have now used every major area of core Java in one project.
