# Lesson 09 – Nested Classes, Sealed Types & Pattern Matching

## Theory
### Nested classes
| Kind | Notes |
|---|---|
| static nested | no outer instance needed |
| inner (non-static) | holds an implicit reference to the outer instance |
| local class | declared inside a method |
| anonymous class | one-off implementation of a class/interface |

### Sealed types (Java 17)
`sealed interface Shape permits Circle, Square {}` – restricts who may implement. Subtypes must be `final`, `sealed` or `non-sealed`. The compiler knows the full set → **exhaustive** `switch` without `default`.

### Pattern matching
- `instanceof` pattern: `if (o instanceof String s && !s.isEmpty())`
- **switch patterns** (Java 21): `case Circle c -> …`, with guards `case Circle c when c.r() > 10 -> …`, and `null` handling `case null ->`.
- **Record patterns** (Java 21): `case Point(int x, int y) -> …` – deconstruct records, even nested.
- Together with records and sealed types this gives **algebraic data types** – a powerful, safe modelling style.

## Practical
`NestedClasses.java`, `SealedAndPatterns.java`.

## Exercises
1. Model `Expr` = `Num | Add | Mul` as sealed records and write `eval`.
2. Replace an anonymous `Comparator` with a lambda.
3. Add a new sealed subtype and watch the compiler flag every non-exhaustive switch.

## Quiz
1. Why prefer a sealed hierarchy to an open one for domain types? *(exhaustive checking)*
2. Can an inner class access the outer's private fields? *(yes)*

## Summary
Sealed types + records + pattern matching = concise, type-safe domain code.
