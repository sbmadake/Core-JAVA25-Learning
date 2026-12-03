import java.util.*;
import java.util.function.*;

public class LambdaBasics {
    @FunctionalInterface
    interface TriFunction<A, B, C, R> { R apply(A a, B b, C c); }

    public static void main(String[] args) {
        Function<Integer, Integer> square = x -> x * x;
        Function<Integer, Integer> plusOne = x -> x + 1;
        System.out.println(square.andThen(plusOne).apply(5) + " " + square.compose(plusOne).apply(5));

        Predicate<String> empty = String::isEmpty;
        System.out.println(empty.negate().test("x") + " " + empty.or(s -> s.length() > 3).test("long!"));

        Supplier<List<String>> maker = ArrayList::new;
        List<String> l = maker.get();
        BiConsumer<List<String>, String> adder = List::add;
        adder.accept(l, "added");
        l.forEach(System.out::println);

        BinaryOperator<Integer> max = BinaryOperator.maxBy(Comparator.naturalOrder());
        System.out.println(max.apply(3, 8));

        TriFunction<Integer, Integer, Integer, Integer> vol = (a, b, c) -> a * b * c;
        System.out.println(vol.apply(2, 3, 4));

        int base = 10;                                    // effectively final
        Function<Integer, Integer> addBase = x -> x + base;
        System.out.println(addBase.apply(5));
    }
}
