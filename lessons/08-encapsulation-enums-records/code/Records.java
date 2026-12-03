import java.util.List;
import java.util.Set;

public class Records {
    record Point(int x, int y) {
        Point {                                   // compact constructor = validation
            if (x < 0 || y < 0) throw new IllegalArgumentException("negative");
        }
        double distanceTo(Point o) { return Math.hypot(x - o.x, y - o.y); }
        static Point origin() { return new Point(0, 0); }
    }

    record Student(String name, List<Integer> marks) {
        Student { marks = List.copyOf(marks); }   // defensive copy
        double average() { return marks.stream().mapToInt(Integer::intValue).average().orElse(0); }
    }

    public static void main(String[] args) {
        Point p = new Point(3, 4);
        System.out.println(p + " dist=" + p.distanceTo(Point.origin()));
        System.out.println(p.equals(new Point(3, 4)) + " " + Set.of(p).contains(new Point(3, 4)));

        Student s = new Student("Mia", List.of(80, 90, 100));
        System.out.println(s + " avg=" + s.average());
        try { new Point(-1, 0); } catch (IllegalArgumentException e) { System.out.println("invalid point"); }
    }
}
