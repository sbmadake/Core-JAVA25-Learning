import java.util.ArrayList;
import java.util.List;

public class Wildcards {
    // producer: we only READ numbers from the list
    static double sum(List<? extends Number> nums) {
        double s = 0;
        for (Number n : nums) s += n.doubleValue();
        return s;
    }

    // consumer: we only WRITE integers into the list
    static void fill(List<? super Integer> sink) {
        for (int i = 1; i <= 3; i++) sink.add(i);
    }

    public static void main(String[] args) {
        System.out.println(sum(List.of(1, 2, 3)) + " " + sum(List.of(1.5, 2.5)));

        List<Number> numbers = new ArrayList<>();
        List<Object> objects = new ArrayList<>();
        fill(numbers);
        fill(objects);
        System.out.println(numbers + " " + objects);

        // Invariance: this would NOT compile
        // List<Number> bad = new ArrayList<Integer>();
    }
}
