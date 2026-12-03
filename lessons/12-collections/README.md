# Lesson 12 – Collections Framework

## Theory
```
Iterable → Collection → List | Set | Queue(Deque)       Map (separate hierarchy)
```
| Interface | Implementations | Notes |
|---|---|---|
| `List` | `ArrayList`, `LinkedList` | ordered, duplicates; ArrayList = fast random access |
| `Set` | `HashSet`, `LinkedHashSet`, `TreeSet` | unique; Hash O(1), Linked keeps insertion order, Tree sorted O(log n) |
| `Map` | `HashMap`, `LinkedHashMap`, `TreeMap`, `ConcurrentHashMap` | key → value |
| `Queue`/`Deque` | `ArrayDeque`, `PriorityQueue` | FIFO / LIFO / priority |

- **Immutable factories**: `List.of`, `Set.of`, `Map.of`, `List.copyOf`.
- **Sorting**: `Comparable` (natural order, `compareTo`) vs `Comparator` (`Comparator.comparing(...).thenComparing(...)`).
- **Iteration**: for-each, `Iterator` (safe `remove`), `forEach`, streams. Modifying a collection while iterating → `ConcurrentModificationException`; use `removeIf`.
- **HashMap internals**: array of buckets; `hashCode` → bucket, `equals` resolves collisions; treeifies long chains (Java 8+). Keys must have consistent `equals/hashCode`.
- **Collections utility**: `sort`, `reverse`, `shuffle`, `max`, `unmodifiableList`, `synchronizedList`, `frequency`.
- **Java 21 sequenced collections**: `getFirst()`, `getLast()`, `reversed()` on lists/deques/`LinkedHashSet`/`LinkedHashMap`.
- Big-O: ArrayList get O(1), add-end O(1) amortised, insert-middle O(n); LinkedList get O(n); HashMap get/put O(1) average.

## Practical
`ListSetMap.java`, `Sorting.java`, `QueueDeque.java`, `WordCounter.java`.

## Exercises
1. Remove duplicates from a list preserving order.
2. Group words by length into `Map<Integer, List<String>>`.
3. Implement an LRU cache by extending `LinkedHashMap` (`removeEldestEntry`).
4. Find the top 3 most frequent words.

## Quiz
1. HashSet vs TreeSet? *(unordered O(1) vs sorted O(log n))*
2. Why override `hashCode` with `equals`? *(HashMap/HashSet lookup relies on both)*
3. How do you safely remove while iterating? *(Iterator.remove / removeIf)*

## Summary
Choose the collection by access pattern; know complexity; prefer interfaces as variable types.
