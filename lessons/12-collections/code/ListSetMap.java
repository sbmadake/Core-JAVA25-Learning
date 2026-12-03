import java.util.*;

public class ListSetMap {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("b", "a", "c", "a"));
        list.add("d");
        list.remove("c");
        list.removeIf(s -> s.equals("d"));
        System.out.println(list + " first=" + list.getFirst() + " last=" + list.getLast());   // Java 21
        System.out.println(list.reversed());

        Set<String> hash = new HashSet<>(list);
        Set<String> linked = new LinkedHashSet<>(list);
        Set<String> tree = new TreeSet<>(list);
        System.out.println(hash + " " + linked + " " + tree);

        Map<String, Integer> stock = new HashMap<>();
        stock.put("apple", 5);
        stock.putIfAbsent("pear", 2);
        stock.merge("apple", 3, Integer::sum);
        stock.computeIfAbsent("kiwi", k -> 0);
        System.out.println(new TreeMap<>(stock));
        for (Map.Entry<String, Integer> e : new TreeMap<>(stock).entrySet())
            System.out.println(e.getKey() + " => " + e.getValue());
        System.out.println(stock.getOrDefault("mango", -1));

        // iterator removal
        Iterator<String> it = list.iterator();
        while (it.hasNext()) if (it.next().equals("a")) it.remove();
        System.out.println(list);

        try {
            List.of(1, 2).add(3);
        } catch (UnsupportedOperationException e) {
            System.out.println("List.of is immutable");
        }
    }
}
