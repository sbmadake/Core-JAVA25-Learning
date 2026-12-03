# Lesson 06 – Classes & Objects (OOP I)

## Theory
- **Class** = blueprint (fields + methods); **object** = instance created with `new`.
- **Constructors**: same name as the class, no return type; can be overloaded and chained with `this(...)`. If you write none, a default no-arg one exists.
- **`this`** refers to the current object.
- **Fields**: instance (per object) vs `static` (per class). Instance initialiser blocks and `static { }` blocks run at creation / class load.
- **Memory**: objects live on the **heap**, local variables & call frames on the **stack**, references point to heap objects. Unreferenced objects are garbage collected.
- **`equals`, `hashCode`, `toString`** – override them for value semantics (contract: equal objects ⇒ equal hash codes).
- **Object lifecycle**: create → use → unreachable → GC.
- The 4 pillars of OOP: **Encapsulation, Inheritance, Polymorphism, Abstraction** (next lessons).

## Practical
`Person.java` (fields, constructors, static counter, equals/hashCode/toString) and `BankAccount.java` (behaviour + validation).

## Exercises
1. Create a `Rectangle` class with `area()` and `perimeter()`.
2. Create a `Counter` with a static field counting instances.
3. Implement `Point` with `equals`/`hashCode` and put two equal points in a `HashSet`.

## Quiz
1. Where are objects stored? *(heap)*
2. What happens if you override `equals` but not `hashCode`? *(hash-based collections misbehave)*
3. Can a constructor be `static`? *(No)*

## Summary
Model real-world things as classes with state and behaviour.
