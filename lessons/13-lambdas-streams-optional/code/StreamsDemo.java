import java.util.*;
import java.util.stream.*;

public class StreamsDemo {
    record Employee(String name, String dept, double salary) {}

    public static void main(String[] args) {
        List<Employee> staff = List.of(
            new Employee("Asha", "IT", 1200), new Employee("Ben", "IT", 1000),
            new Employee("Cara", "HR", 800), new Employee("Dev", "HR", 900),
            new Employee("Eli", "Ops", 700));

        System.out.println(IntStream.rangeClosed(1, 20).filter(n -> n % 2 == 0).map(n -> n * n).sum());

        System.out.println(staff.stream().filter(e -> e.salary() > 850).map(Employee::name).toList());

        Map<String, Double> avg = staff.stream()
            .collect(Collectors.groupingBy(Employee::dept, TreeMap::new, Collectors.averagingDouble(Employee::salary)));
        System.out.println(avg);

        Map<Boolean, List<String>> parts = staff.stream()
            .collect(Collectors.partitioningBy(e -> e.salary() >= 900, Collectors.mapping(Employee::name, Collectors.toList())));
        System.out.println(parts);

        System.out.println(staff.stream().map(Employee::name).collect(Collectors.joining(", ", "[", "]")));
        System.out.println(staff.stream().mapToDouble(Employee::salary).summaryStatistics());
        System.out.println(staff.stream().max(Comparator.comparingDouble(Employee::salary)).get());

        List<List<Integer>> nested = List.of(List.of(1, 2), List.of(3), List.of(4, 5));
        System.out.println(nested.stream().flatMap(List::stream).map(n -> n * 10).toList());

        System.out.println(Stream.iterate(1, n -> n * 2).limit(8).toList());
        System.out.println(Stream.of("b", "a", "b", "c").distinct().sorted().toList());
        System.out.println(staff.stream().anyMatch(e -> e.dept().equals("Ops")));
        System.out.println(staff.stream().map(Employee::salary).reduce(0.0, Double::sum));
    }
}
