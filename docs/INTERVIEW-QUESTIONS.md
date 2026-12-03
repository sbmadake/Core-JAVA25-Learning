# Core Java interview questions (with short answers)

## Basics
1. **JDK vs JRE vs JVM?** JDK = tools + JRE; JRE = JVM + libraries; JVM runs bytecode.
2. **Why is Java platform independent?** Compiled to bytecode that any JVM can run.
3. **`==` vs `equals`?** `==` compares references/primitive values; `equals` compares logical equality.
4. **Why is `String` immutable?** Pooling, security, thread-safety, cached hash code.
5. **`String` vs `StringBuilder` vs `StringBuffer`?** Immutable / mutable fast / mutable synchronized.
6. **Pass-by-value or reference?** Always by value (object references are copied).
7. **What are autoboxing and unboxing?** Automatic primitive ⇄ wrapper conversion.
8. **`final`, `finally`, `finalize`?** Constant/no-override; always-run block; deprecated GC hook.

## OOP
9. **Four pillars?** Encapsulation, inheritance, polymorphism, abstraction.
10. **Overloading vs overriding?** Compile-time same name different params / runtime replacement in a subclass.
11. **Abstract class vs interface?** State + partial implementation vs contract (+ default methods); many interfaces allowed.
12. **Can constructors be overridden?** No.
13. **Composition vs inheritance?** Has-a vs is-a; prefer composition.
14. **What is `static`?** Belongs to the class, not instances.
15. **What is a record / sealed class?** Immutable data carrier / restricted hierarchy.

## Exceptions
16. **Checked vs unchecked?** Compile-time enforced vs `RuntimeException`.
17. **Does `finally` always run?** Yes, except `System.exit`, JVM crash, or infinite loop before it.
18. **try-with-resources?** Auto-closes `AutoCloseable`s.

## Collections
19. **ArrayList vs LinkedList?** Array-backed O(1) get vs node-based O(n) get, O(1) insert at known node.
20. **HashMap internals?** Buckets by hash; collisions → linked list/tree; resize at load factor 0.75.
21. **HashMap vs ConcurrentHashMap vs Hashtable?** Unsynchronised / fine-grained concurrency / fully synchronised legacy.
22. **Comparable vs Comparator?** Natural order inside the class vs external ordering strategy.
23. **fail-fast iterators?** Throw `ConcurrentModificationException` on structural change.
24. **Why must `hashCode` and `equals` be consistent?** Equal objects must have equal hashes.

## Java 8+
25. **Lambda / functional interface?** Anonymous function for a single-abstract-method interface.
26. **Stream vs Collection?** Pipeline of computations vs data store; streams are lazy and single-use.
27. **`map` vs `flatMap`?** One-to-one vs one-to-many flattening.
28. **`Optional.orElse` vs `orElseGet`?** Eager vs lazy default.

## Concurrency & JVM
29. **`synchronized` vs `Lock`?** Built-in monitor vs flexible explicit lock (tryLock, fairness).
30. **`volatile`?** Visibility/ordering guarantee, no atomicity.
31. **Deadlock?** Circular lock wait; avoid with lock ordering/timeouts.
32. **Thread pool benefits?** Reuse, bounded resources.
33. **Virtual threads?** JVM-managed cheap threads for blocking I/O workloads.
34. **Heap vs stack?** Objects vs frames/locals.
35. **How does GC decide what to collect?** Unreachable from GC roots.
36. **What causes `OutOfMemoryError` / `StackOverflowError`?** Heap exhaustion or leak / too-deep recursion.
37. **Class loading order?** Bootstrap → Platform → Application, parent delegation.
