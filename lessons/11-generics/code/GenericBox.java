import java.util.List;

public class GenericBox {
    static class Box<T> {
        private T value;
        Box(T value) { this.value = value; }
        T get() { return value; }
        void set(T v) { value = v; }
        <R> Box<R> map(java.util.function.Function<T, R> f) { return new Box<>(f.apply(value)); }
        @Override public String toString() { return "Box(" + value + ")"; }
    }

    record Pair<A, B>(A first, B second) {
        Pair<B, A> swap() { return new Pair<>(second, first); }
    }

    static <T extends Comparable<T>> T max(List<T> items) {
        T best = items.get(0);
        for (T t : items) if (t.compareTo(best) > 0) best = t;
        return best;
    }

    public static void main(String[] args) {
        Box<String> b = new Box<>("hello");
        Box<Integer> len = b.map(String::length);
        System.out.println(b + " " + len);

        Pair<String, Integer> p = new Pair<>("age", 30);
        System.out.println(p + " -> " + p.swap());

        System.out.println(max(List.of(3, 9, 4)) + " " + max(List.of("pear", "apple", "zebra")));
    }
}
