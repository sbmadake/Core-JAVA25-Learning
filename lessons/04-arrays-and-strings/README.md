# Lesson 04 – Arrays & Strings

## Theory
### Arrays
Fixed-size, same-type, zero-indexed objects. `int[] a = new int[5];` `int[] b = {1,2,3};` `a.length`. 2-D: `int[][] m = new int[3][4];`. Index out of range → `ArrayIndexOutOfBoundsException`.
Utilities in `java.util.Arrays`: `toString`, `deepToString`, `sort`, `binarySearch`, `fill`, `copyOf`, `copyOfRange`, `equals`, `asList`, `stream`.

### Strings
- `String` is **immutable**; modifications create new objects. Literals are pooled in the *string pool*.
- Compare with `equals` / `equalsIgnoreCase`, never `==`.
- Common methods: `length`, `charAt`, `substring`, `indexOf`, `contains`, `replace`, `split`, `trim`/`strip`, `toUpperCase`, `isBlank`, `repeat`, `join`, `chars()`.
- `StringBuilder` (fast, not thread-safe) for building strings in loops; `StringBuffer` is the synchronized old sibling.
- **Text blocks** `"""` for multi-line text. **`String.format` / `formatted`** for formatting.
- Regex: `matches`, `replaceAll`, `Pattern` / `Matcher`.

## Practical
`ArrayDemo.java`, `StringDemo.java`, `StringBuilderBenchmark.java`.

## Exercises
1. Reverse a string and check for palindromes.
2. Count vowels and word frequency in a sentence.
3. Find the second-largest number in an array without sorting.
4. Rotate an array by k positions.

## Quiz
1. Why is `String` immutable? *(security, pooling, thread-safety, hash caching)*
2. `"a" + "b" == "ab"`? *(true – compile-time constants are pooled)*
3. When use `StringBuilder`? *(many concatenations in loops)*

## Summary
Know arrays for fixed data, strings for text, `StringBuilder` for building.
