# Lesson 20 – Design Patterns & Best Practices

## Theory
### SOLID
- **S**ingle responsibility – one reason to change
- **O**pen/closed – open for extension, closed for modification
- **L**iskov substitution – subtypes must be usable as their base type
- **I**nterface segregation – small, focused interfaces
- **D**ependency inversion – depend on abstractions, inject dependencies

### Patterns covered
| Pattern | Type | Idea |
|---|---|---|
| Singleton | creational | one instance (prefer an `enum`) |
| Factory | creational | create objects without exposing `new` |
| Builder | creational | step-by-step construction of complex objects |
| Strategy | behavioural | swap algorithms at runtime (lambdas!) |
| Observer | behavioural | notify subscribers of changes |
| Decorator | structural | wrap an object to add behaviour |
| Template Method | behavioural | skeleton in a base class, steps in subclasses |

### Clean-code habits
Meaningful names, small methods, no magic numbers, favour immutability, composition over inheritance, `Optional` instead of `null` returns, fail fast, write tests, keep code formatted, document *why* not *what*.

## Practical
`Patterns.java` – all seven patterns in one runnable file.

## Exercises
1. Add a `Command` pattern with undo for a text editor.
2. Replace an `if/else` chain on a type with polymorphism.
3. Implement the Observer pattern using `java.util.function.Consumer`.

## Quiz
1. Best way to implement a Singleton in Java? *(single-element enum)*
2. Strategy in modern Java? *(pass a lambda / functional interface)*

## Summary
Patterns are vocabulary, not goals. Use them when they remove duplication or coupling.
