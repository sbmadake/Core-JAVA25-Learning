# Lesson 11 – Generics

## Theory
- **Generics** add compile-time type safety and remove casts: `List<String>` instead of raw `List`.
- **Generic class**: `class Box<T> { T value; }`. **Generic method**: `static <T> T first(List<T> l)`.
- **Bounded types**: `<T extends Comparable<T>>` – T must be comparable.
- **Wildcards**: `?` unknown, `? extends Number` (read-only *producer*), `? super Integer` (write-only *consumer*). Rule **PECS**: Producer Extends, Consumer Super.
- **Type erasure**: generic type info is removed at runtime → no `new T()`, no `T[]` creation, no `instanceof List<String>`.
- Generics are **invariant**: `List<Integer>` is *not* a `List<Number>`.
- **Diamond**: `new ArrayList<>()` infers the type.
- Primitives can't be type arguments – use wrappers.

## Practical
`GenericBox.java` (class, method, bounded), `Wildcards.java` (PECS).

## Exercises
1. Write `Pair<A,B>` with `swap()`.
2. Write `max(List<T>)` for any Comparable.
3. Write `copy(List<? super T> dest, List<? extends T> src)`.

## Quiz
1. What is type erasure? *(generic types removed at compile time → raw types at runtime)*
2. `List<Object> = new ArrayList<String>()`? *(compile error – invariance)*

## Summary
Use generics everywhere; remember PECS for flexible APIs.
