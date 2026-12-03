# Lesson 10 – Exception Handling

## Theory
- An **exception** is an event that disrupts normal flow. Hierarchy: `Throwable` → `Error` (JVM problems: `OutOfMemoryError`, don't catch) and `Exception`.
  - **Checked** exceptions (`IOException`, `SQLException`) – must be caught or declared with `throws`.
  - **Unchecked** (`RuntimeException` subclasses: `NullPointerException`, `IllegalArgumentException`, `ArrayIndexOutOfBoundsException`) – programming errors.
- **try / catch / finally**; multi-catch `catch (A | B e)`.
- **try-with-resources**: auto-closes anything implementing `AutoCloseable`; suppressed exceptions are kept.
- **throw** creates/raises; **throws** declares.
- **Custom exceptions**: extend `Exception` (checked) or `RuntimeException`. Preserve the cause: `new MyEx("msg", cause)`.
- **Best practices**: catch specific types, never swallow silently, don't use exceptions for normal flow, fail fast with validation (`Objects.requireNonNull`), log or rethrow – not both, clean up in `finally`/try-with-resources.
- Helpful NullPointerException messages (Java 14+) tell exactly what was null.
- Prefer `Optional` for "maybe absent" return values.

## Practical
`ExceptionBasics.java`, `CustomException.java`, `TryWithResources.java`.

## Exercises
1. Write `parseAge(String)` that throws a custom `InvalidAgeException`.
2. Make a resource class that prints when opened/closed and use it in try-with-resources.
3. Wrap a low-level exception in a domain exception keeping the cause.

## Quiz
1. Checked vs unchecked? *(checked must be handled/declared at compile time)*
2. Does `finally` run after `return` in `try`? *(yes)*
3. Order of catch blocks? *(most specific first)*

## Summary
Handle what you can, propagate what you can't, never hide errors.
