# Lesson 16 – Concurrency Utilities & Virtual Threads

## Theory
- **Executor framework**: don't create threads by hand; submit tasks to a pool.
  `ExecutorService pool = Executors.newFixedThreadPool(4);` → `submit(Callable)` returns a `Future` (`get()` blocks). Always `shutdown()` (or use try-with-resources on Java 19+).
- **Virtual threads** (Java 21, stable): lightweight threads managed by the JVM – ideal for blocking I/O at massive scale.
  `Executors.newVirtualThreadPerTaskExecutor()` or `Thread.ofVirtual().start(r)`. Don't pool them; don't use them for CPU-bound work.
- **CompletableFuture**: compose async work – `supplyAsync`, `thenApply`, `thenCompose`, `thenCombine`, `allOf`, `exceptionally`, `join`.
- **Synchronizers**: `CountDownLatch`, `CyclicBarrier`, `Semaphore`, `Phaser`.
- **Locks**: `ReentrantLock` (try-lock, fairness), `ReadWriteLock`, `StampedLock`.
- **Atomics**: `AtomicInteger`, `LongAdder` – lock-free counters.
- **Concurrent collections**: `ConcurrentHashMap`, `CopyOnWriteArrayList`, `BlockingQueue` (`ArrayBlockingQueue`, `LinkedBlockingQueue`).
- **ScheduledExecutorService** for periodic tasks.
- **Best practices**: prefer immutability, confine state to a thread, use higher-level utilities over `wait/notify`, name your threads, handle `InterruptedException` properly.

## Practical
`ExecutorDemo.java`, `CompletableFutureDemo.java`, `VirtualThreadsDemo.java`, `SynchronizersDemo.java`.

## Exercises
1. Download-simulation: run 10 tasks in a pool, collect results via `invokeAll`.
2. Combine two `CompletableFuture`s and handle failure with `exceptionally`.
3. Build a bounded producer-consumer with `ArrayBlockingQueue`.

## Quiz
1. Why use a thread pool? *(reuse threads, bound resources, simpler API)*
2. When are virtual threads a bad fit? *(CPU-bound tasks; code pinned by long synchronized blocks)*

## Summary
Use executors/virtual threads and CompletableFuture; reach for locks only when needed.
