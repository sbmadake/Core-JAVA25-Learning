# Lesson 21 – Build Tools, Modules & Unit Testing

## Theory
### Project layout & build tools
Real projects use **Maven** or **Gradle** to compile, test, package and manage dependencies.
```
my-app/
 ├─ pom.xml                      (Maven)  or build.gradle (Gradle)
 └─ src/
     ├─ main/java/...            production code
     ├─ main/resources/          config files
     └─ test/java/...            tests
```
Maven lifecycle: `mvn clean` → `compile` → `test` → `package` (creates a JAR) → `install`. Dependencies are declared by *groupId:artifactId:version* and downloaded from Maven Central.

### Packaging
`java -jar app.jar` runs an executable JAR (needs `Main-Class` in the manifest). `jlink`/`jpackage` produce custom runtimes/installers.

### Modules (JPMS, Java 9+)
`module-info.java` declares `requires` and `exports` – strong encapsulation of packages. Most apps still run on the classpath; know modules exist and why reflection sometimes needs `--add-opens`.

### Unit testing with JUnit 5
- `@Test`, `@BeforeEach`, `@AfterEach`, `@ParameterizedTest`, `@Disabled`, `assertEquals`, `assertThrows`, `assertAll`.
- **Mockito** replaces collaborators with mocks (`when(...).thenReturn(...)`, `verify(...)`).
- **AAA** structure: Arrange → Act → Assert. Test behaviour, one reason to fail per test, fast and deterministic (inject `Clock`, avoid sleeping).
- **TDD**: red → green → refactor.
- **Logging** (SLF4J + Logback) instead of `System.out` in real code. Know the levels: ERROR, WARN, INFO, DEBUG, TRACE.

## Practical
`code/maven-example/` is a complete mini Maven project with a `Calculator` and JUnit 5 tests.
```bash
cd lessons/21-build-tools-and-testing/code/maven-example
mvn test          # needs Maven + internet for the first dependency download
mvn package
java -cp target/classes com.example.Main
```
`code/SimpleAssertions.java` shows what a test framework does internally and runs with plain `java` (no Maven needed).

## Exercises
1. Add a `divide` method that throws on zero and test it with `assertThrows`.
2. Add a parameterised test for `isPrime`.
3. Package the project and run the JAR.

## Quiz
1. What does `mvn package` do? *(compiles, tests and builds the JAR)*
2. Why mock a collaborator? *(isolate the unit under test)*

## Summary
Use Maven/Gradle, write fast automated tests, and keep tests next to the code they protect.
