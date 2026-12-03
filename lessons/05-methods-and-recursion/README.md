# Lesson 05 – Methods & Recursion

## Theory
- A **method**: `modifiers returnType name(params) { body }`. `void` returns nothing.
- Java is **pass-by-value**: primitives copy the value; for objects the *reference* is copied (you can mutate the object but not re-point the caller's variable).
- **Overloading**: same name, different parameter lists (not just return type).
- **Varargs**: `int sum(int... nums)`.
- **Static vs instance** methods; `static` belongs to the class.
- **Recursion**: a method calling itself with a base case. Deep recursion → `StackOverflowError`. Many problems have an iterative alternative.
- **Pure methods** (no side-effects) are easier to test.

## Practical
`Methods.java` – overloading, varargs, pass-by-value. `Recursion.java` – factorial, fibonacci (with memo), power, Towers of Hanoi, permutations.

## Exercises
1. Write `gcd(a,b)` recursively.
2. Write `isPalindrome` recursively.
3. Generate all subsets of a set.
4. Implement binary search recursively.

## Quiz
1. Is Java pass-by-reference? *(No – always pass-by-value, references are values)*
2. Can you overload by return type only? *(No)*

## Summary
Small, focused methods with clear names. Base case first in every recursion.
