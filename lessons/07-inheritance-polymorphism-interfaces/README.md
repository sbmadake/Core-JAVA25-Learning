# Lesson 07 – Inheritance, Polymorphism, Abstract Classes & Interfaces

## Theory
- **Inheritance** (`extends`): a subclass reuses and specialises a superclass ("is-a"). Single class inheritance only. `super(...)` calls the parent constructor; `super.method()` calls the parent's version.
- **Overriding** (`@Override`): same signature, runtime-chosen. **Overloading** is compile-time.
- **Polymorphism**: a `Shape` variable can hold a `Circle`; the JVM picks the right method at runtime (*dynamic dispatch*). Fields and static methods are *not* polymorphic.
- **`abstract` class**: can't be instantiated; may mix abstract and concrete methods and state.
- **`interface`**: a contract. Methods are `public abstract` by default; can have `default`, `static`, `private` methods. A class can implement many interfaces.
- **Abstract class vs interface**: abstract class = shared state + partial implementation; interface = capability. Prefer interfaces + composition.
- **`final`** on a class/method prevents extension/overriding.
- **Composition over inheritance**: "has-a" is often more flexible than "is-a".
- **`Object`** is the root class of everything.
- **instanceof & casting**: `if (s instanceof Circle c) { c.radius(); }`.

## Practical
`Shapes.java` – abstract class and polymorphism. `Interfaces.java` – interfaces, default methods, multiple implementation, strategy via lambda.

## Exercises
1. Create `Employee` → `Manager`, `Developer` with a `salary()` override.
2. Add a new shape without touching the code that prints areas.
3. Make a `Flyable` and `Swimmable` interface and a `Duck` that implements both.

## Quiz
1. Can an interface have state? *(only `static final` constants)*
2. What decides which overridden method runs? *(the runtime type of the object)*
3. Can you inherit from two classes? *(No; but implement many interfaces)*

## Summary
Program to interfaces, use polymorphism to remove `if/else` type checks.
