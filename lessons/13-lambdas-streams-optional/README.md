# Lesson 13 – Lambdas, Functional Interfaces, Streams & Optional

## Theory
- **Lambda**: `(a, b) -> a + b` – an inline implementation of a *functional interface* (exactly one abstract method). Captured local variables must be effectively final.
- **Method references**: `String::length`, `System.out::println`, `Person::new`.
- **Built-in functional interfaces** (`java.util.function`): `Function<T,R>`, `Predicate<T>`, `Consumer<T>`, `Supplier<T>`, `UnaryOperator<T>`, `BinaryOperator<T>`, plus primitive versions (`IntPredicate`…).
- **Streams**: declarative pipelines. *source* → *intermediate* ops (lazy: `filter`, `map`, `flatMap`, `sorted`, `distinct`, `limit`, `peek`) → *terminal* op (`collect`, `forEach`, `reduce`, `count`, `anyMatch`, `findFirst`, `toList`).
- **Collectors**: `toList`, `toSet`, `toMap`, `groupingBy`, `partitioningBy`, `counting`, `joining`, `summingInt`, `averagingDouble`.
- **Primitive streams**: `IntStream.range(0, 10)`, `mapToInt`, `sum`, `summaryStatistics`.
- Streams are single-use, don't modify the source, and **parallel streams** only help CPU-heavy, large, stateless work.
- **Optional<T>**: explicit "maybe empty": `map`, `flatMap`, `orElse`, `orElseGet`, `orElseThrow`, `ifPresent`. Use for return values; not for fields/parameters.

## Practical
`LambdaBasics.java`, `StreamsDemo.java`, `OptionalDemo.java`.

## Exercises
1. Sum of squares of the even numbers 1–20 using streams.
2. Group employees by department and compute the average salary.
3. Flatten a `List<List<Integer>>`.
4. Find the first word longer than 5 characters, else "none".

## Quiz
1. Intermediate vs terminal operation? *(intermediate are lazy and return streams; terminal triggers execution)*
2. `orElse` vs `orElseGet`? *(orElse always evaluates its argument; orElseGet is lazy)*

## Summary
Streams express *what*, loops express *how*. Keep pipelines short and readable.
