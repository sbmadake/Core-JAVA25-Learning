# Lesson 02 – Variables, Data Types & Operators

## Goals
Declare variables, pick the right type, convert between types, use operators.

## Theory
### Primitive types (8)
| Type | Size | Example |
|---|---|---|
| `byte` | 8 bit | `byte b = 100;` |
| `short` | 16 bit | `short s = 30000;` |
| `int` | 32 bit | `int i = 42;` |
| `long` | 64 bit | `long l = 10_000_000_000L;` |
| `float` | 32 bit | `float f = 3.14f;` |
| `double` | 64 bit | `double d = 3.14;` |
| `char` | 16 bit Unicode | `char c = 'A';` |
| `boolean` | true/false | `boolean ok = true;` |

Everything else (e.g. `String`, arrays, your classes) is a **reference type**. Each primitive has a **wrapper** (`Integer`, `Double`, …) with *autoboxing*.

### var
`var list = new ArrayList<String>();` – local type inference (the type is still static).

### Casting
- **Widening** (automatic): `int → long → double`.
- **Narrowing** (explicit, may lose data): `int x = (int) 3.99;` → `3`.

### Operators
Arithmetic `+ - * / %`, comparison `== != < > <= >=`, logical `&& || !`, assignment `= += -=`, increment `++ --`, ternary `a ? b : c`, bitwise `& | ^ ~ << >> >>>`.
Integer division truncates: `7 / 2 == 3`. Floating point is inexact: `0.1 + 0.2 != 0.3` – use `BigDecimal` for money.

### Constants
`final double PI = 3.14159;`

## Practical
`Types.java` – every primitive, overflow, casting. `Operators.java` – operators and precedence. `Input.java` – reading keyboard input with `Scanner`.

## Exercises
1. Convert Celsius to Fahrenheit.
2. Swap two variables with and without a third variable.
3. Explain why `(byte) 200` prints `-56`.

## Quiz
1. Result of `10 / 4`? *(2)* `10 / 4.0`? *(2.5)*
2. `==` on two `String` objects compares…? *(references – use `equals`)*
3. Default value of an `int` field? *(0)*

## Summary
Pick the smallest sensible type, be careful with integer division, overflow and floating point.
