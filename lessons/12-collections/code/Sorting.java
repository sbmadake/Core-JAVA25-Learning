import java.util.*;

public class Sorting {
    static class Employee implements Comparable<Employee> {
        final String name; final String dept; final double salary;
        Employee(String n, String d, double s) { name = n; dept = d; salary = s; }
        @Override public int compareTo(Employee o) { return name.compareTo(o.name); }   // natural order
        @Override public String toString() { return name + "(" + dept + "," + (int) salary + ")"; }
    }

    public static void main(String[] args) {
        List<Employee> staff = new ArrayList<>(List.of(
            new Employee("Zoe", "IT", 900), new Employee("Adam", "HR", 700),
            new Employee("Mira", "IT", 1200), new Employee("Bob", "HR", 700)));

        Collections.sort(staff);
        System.out.println("natural     : " + staff);

        staff.sort(Comparator.comparingDouble((Employee e) -> e.salary).reversed()
                             .thenComparing(e -> e.name));
        System.out.println("salary desc : " + staff);

        staff.sort(Comparator.comparing((Employee e) -> e.dept).thenComparing(e -> e.name, Comparator.reverseOrder()));
        System.out.println("dept, name desc: " + staff);
    }
}
