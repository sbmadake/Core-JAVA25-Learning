# Lesson 01 – Introduction & Setup

## Goals
Understand what Java is, how it runs, install a JDK and run your first program.

## Theory
- **Java** is a general-purpose, class-based, object-oriented, statically typed language. *Write once, run anywhere*: source (`.java`) → compiled by `javac` to **bytecode** (`.class`) → executed by the **JVM**.
- **JDK** (Development Kit) = compiler + tools + JRE. **JRE** = JVM + libraries. **JVM** = executes bytecode, manages memory (garbage collection).
- **LTS releases**: Java 8, 11, 17, 21, 25 (Sept 2025). A new version appears every 6 months; use an LTS for learning. This course runs on **Java 21 or newer**.
- **Structure of a program**: a class, a `main` method (the entry point), statements ending with `;`.
- **Naming**: classes `PascalCase`, methods/variables `camelCase`, constants `UPPER_SNAKE_CASE`, packages lowercase.
- Comments: `// line`, `/* block */`, `/** javadoc */`.

## Practical
1. Install a JDK (Temurin / Oracle / OpenJDK) and check: `java -version` and `javac -version`.
2. Run directly (source-file mode, Java 11+):
   ```bash
   java lessons/01-introduction-and-setup/code/HelloWorld.java
   ```
3. Classic way:
   ```bash
   cd lessons/01-introduction-and-setup/code
   javac HelloWorld.java      # creates HelloWorld.class
   java HelloWorld
   ```
4. Look at the bytecode: `javap -c HelloWorld`.

## Exercises
1. Print your name and city on two lines.
2. Break the code on purpose (remove a `;`) and read the compiler error.
3. Use `System.getProperty("os.name")` to print your OS.

## Quiz
1. JDK vs JRE vs JVM? *(tools+JRE / JVM+libs / bytecode executor)*
2. Which method starts a program? *(`public static void main(String[] args)`)*
3. What file does `javac` produce? *(`.class` bytecode)*

## Summary
Source → bytecode → JVM. Install an LTS JDK and you can run everything in this repo.
