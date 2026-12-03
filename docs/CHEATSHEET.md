# Core Java cheat sheet

```java
// types
int i = 1; long l = 1L; double d = 1.0; boolean b = true; char c = 'a'; var x = List.of(1);
// strings
s.length() s.charAt(0) s.substring(1,3) s.split(",") s.equals(t) String.join("-", a, b) s.formatted(args)
// control
if (...) {} else {}   switch (x) { case 1 -> "a"; default -> "b"; }   for (T t : coll) {}   while (...) {}
// class
public class Dog extends Animal implements Pet { private final String name; Dog(String n){ super(); name=n; } }
record Point(int x, int y) {}    enum Color { RED, GREEN }    sealed interface S permits A, B {}
// collections
List<T> l = new ArrayList<>();  Set<T> s = new HashSet<>();  Map<K,V> m = new HashMap<>();  Deque<T> q = new ArrayDeque<>();
// streams
list.stream().filter(p).map(f).sorted().collect(Collectors.toList());   list.stream().toList();
// optional
Optional.ofNullable(x).map(f).orElse(dflt);
// exceptions
try { ... } catch (IOException | RuntimeException e) { ... } finally { ... }
try (var r = open()) { ... }
// concurrency
try (var ex = Executors.newVirtualThreadPerTaskExecutor()) { ex.submit(task); }
CompletableFuture.supplyAsync(() -> 1).thenApply(x -> x + 1).join();
```
| Collection | Ordered | Unique | Lookup |
|---|---|---|---|
| ArrayList | insertion | no | O(1) by index |
| LinkedList | insertion | no | O(n) |
| HashSet | no | yes | O(1) |
| LinkedHashSet | insertion | yes | O(1) |
| TreeSet | sorted | yes | O(log n) |
| HashMap | no | keys | O(1) |
| TreeMap | sorted keys | keys | O(log n) |

| Command | Meaning |
|---|---|
| `javac A.java` | compile |
| `java A` / `java A.java` | run |
| `java -jar app.jar` | run a jar |
| `javap -c A` | disassemble |
| `jshell` | interactive REPL |
