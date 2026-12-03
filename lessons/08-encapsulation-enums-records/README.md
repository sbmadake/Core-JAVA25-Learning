# Lesson 08 – Encapsulation, Packages, Enums & Records

## Theory
- **Encapsulation**: hide state (`private`), expose behaviour. Validate in setters/constructors.
- **Access modifiers**: `private` (class) < *package-private* (default) < `protected` (package + subclasses) < `public`.
- **Packages & imports**: `package com.example.app;` organises code; folder structure must match. `import static` imports static members.
- **Immutability**: `final` fields, no setters, defensive copies → thread-safe and simple. `String`, `Integer`, `LocalDate` are immutable.
- **Enums**: a fixed set of constants; can have fields, constructors, methods, abstract methods, and implement interfaces. `values()`, `valueOf()`, `ordinal()`. Use `EnumMap` / `EnumSet`.
- **Records** (Java 16+): concise immutable data carriers: `record Point(int x, int y) {}` → constructor, accessors `x()`, `equals`, `hashCode`, `toString`. A *compact constructor* validates.
- **`final` keyword**: variable (constant), method (no override), class (no subclass).
- **Static nested/utility classes** hold helpers; make constructors private.

## Practical
`Enums.java`, `Records.java`, `ImmutableDemo.java`.

## Exercises
1. Create an `OrderStatus` enum with allowed transitions.
2. Convert a `Person` class to a record.
3. Make a class immutable even though it holds a `List`.

## Quiz
1. Can a record extend a class? *(No; it can implement interfaces)*
2. Default access level with no modifier? *(package-private)*

## Summary
Hide details, prefer immutability, use enums and records for clear domain models.
