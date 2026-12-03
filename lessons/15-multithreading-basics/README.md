# Lesson 15 – Multithreading Basics

## Theory
- **Process vs thread**: a process has its own memory; threads share the process heap.
- **Creating threads**: `new Thread(runnable).start()` (never call `run()` directly). Extending `Thread` is discouraged; implement `Runnable`/`Callable`.
- **Lifecycle**: NEW → RUNNABLE → (BLOCKED / WAITING / TIMED_WAITING) → TERMINATED.
- Useful methods: `join()`, `sleep()`, `interrupt()`, `isAlive()`, `setDaemon(true)`, `Thread.currentThread()`.
- **Race condition**: two threads read-modify-write shared state → lost updates.
- **`synchronized`** (method/block) gives mutual exclusion + visibility using the object's *monitor lock*. `wait()/notify()/notifyAll()` coordinate threads.
- **`volatile`**: guarantees visibility (and ordering), **not** atomicity.
- **Deadlock**: threads wait for each other's locks → always acquire locks in a consistent order.
- **Java Memory Model**: *happens-before* rules define visibility between threads.
- **ThreadLocal**: per-thread copies.
- **Virtual threads** (Java 21): cheap threads – see lesson 16.

## Practical
`ThreadBasics.java`, `RaceCondition.java` (bug + fix), `ProducerConsumer.java` (wait/notify), `DeadlockDemo.java` (explanation with a safe ordering).

## Exercises
1. Run 4 threads each incrementing a shared counter 100 000 times; make the result correct.
2. Print odd/even numbers alternately from two threads.
3. Implement a thread-safe singleton.

## Quiz
1. `start()` vs `run()`? *(start creates a new thread, run executes in the caller)*
2. Does `volatile` make `count++` safe? *(No – not atomic)*
3. Four conditions for deadlock? *(mutual exclusion, hold & wait, no pre-emption, circular wait)*

## Summary
Shared mutable state is the enemy: avoid it, or protect it consistently.
