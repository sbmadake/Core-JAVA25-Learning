# Lesson 03 – Control Flow

## Theory
- **if / else if / else**
- **switch** – classic `case:` with `break`, and the modern **switch expression**:
  ```java
  String type = switch (day) { case SAT, SUN -> "weekend"; default -> "weekday"; };
  ```
  (no fall-through, returns a value, must be exhaustive). Use `yield` inside a block.
- **Loops**: `for`, enhanced `for (T x : collection)`, `while`, `do-while`.
- **break** leaves a loop, **continue** skips to the next iteration, **labels** (`outer:`) target nested loops.
- Avoid infinite loops: make sure the condition changes.

## Practical
`Conditions.java`, `Loops.java`, `Patterns.java` (nested loops, printing shapes), `GuessGame.java` (a mini game with a seeded Random).

## Exercises
1. FizzBuzz 1–100.
2. Print the first 15 Fibonacci numbers.
3. Check whether a number is prime.
4. Print a pyramid of `*` with 5 rows.

## Quiz
1. Difference between `while` and `do-while`? *(do-while runs at least once)*
2. What is fall-through? *(classic switch continuing into the next case without `break`)*

## Summary
Prefer switch expressions and enhanced for; keep loops simple and readable.
