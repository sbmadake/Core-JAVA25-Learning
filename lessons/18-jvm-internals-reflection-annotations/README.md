# Lesson 18 – JVM Internals, Reflection & Annotations

## Theory
### JVM architecture
- **Class loader subsystem**: Bootstrap → Platform → Application loaders (parent delegation). Loading → linking (verify, prepare, resolve) → initialisation.
- **Runtime data areas**: **Heap** (objects; young gen = Eden + Survivors, old gen), **Metaspace** (class metadata), **Thread stacks** (frames, locals), **PC register**, **native stacks**.
- **Execution engine**: interpreter + **JIT compiler** (C1/C2) compiles hot code to native.
- **Garbage collection**: reachable-from-GC-roots objects are live. Collectors: Serial, Parallel, **G1 (default)**, **ZGC** & Shenandoah (low latency). Tune with `-Xms -Xmx -XX:+UseZGC`. Reading logs: `-Xlog:gc`.
- **Reference types**: strong, `SoftReference`, `WeakReference`, `PhantomReference`.
- **Memory leaks** in Java = objects still reachable but no longer needed (static collections, listeners, ThreadLocals).
- **Tools**: `jcmd`, `jps`, `jstack`, `jmap`, `jstat`, **JFR** (Flight Recorder), VisualVM.

### Reflection
Inspect and manipulate classes at runtime: `Class<?>`, `getDeclaredMethods()`, `getDeclaredFields()`, `newInstance` via constructor, `Method.invoke`. Powers frameworks (Spring, Hibernate, JUnit). Slower, breaks encapsulation, restricted by modules.

### Annotations
Metadata: `@Override`, `@Deprecated`, `@FunctionalInterface`, `@SuppressWarnings`. Custom: `@interface` with `@Retention(RUNTIME)` and `@Target`. Processed via reflection (runtime) or annotation processors (compile time).

## Practical
`MemoryDemo.java`, `ReflectionDemo.java`, `CustomAnnotation.java` (a mini test runner like JUnit), `WeakRefDemo.java`.

## Exercises
1. Trigger `OutOfMemoryError` with `-Xmx16m` and a growing list; read the message.
2. Write `@NotNull`-style annotation and a validator via reflection.
3. Run `java -Xlog:gc ...` on the memory demo and interpret.

## Quiz
1. Where are objects allocated? *(heap)*
2. What is parent delegation? *(a class loader asks its parent first)*
3. Default GC in modern Java? *(G1)*

## Summary
Understanding the JVM helps you debug performance and memory problems.
