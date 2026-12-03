import java.util.EnumMap;
import java.util.Map;

public class Enums {
    enum Planet {
        MERCURY(3.303e+23, 2.4397e6),
        EARTH(5.976e+24, 6.37814e6);

        private final double mass, radius;
        Planet(double mass, double radius) { this.mass = mass; this.radius = radius; }
        double surfaceGravity() { return 6.67300E-11 * mass / (radius * radius); }
    }

    enum Op {
        ADD("+") { int apply(int a, int b) { return a + b; } },
        MUL("*") { int apply(int a, int b) { return a * b; } };
        final String symbol;
        Op(String s) { symbol = s; }
        abstract int apply(int a, int b);
    }

    enum Level { LOW, MEDIUM, HIGH }

    public static void main(String[] args) {
        for (Planet p : Planet.values())
            System.out.printf("%s gravity %.2f%n", p, p.surfaceGravity());
        for (Op op : Op.values())
            System.out.println("6 " + op.symbol + " 7 = " + op.apply(6, 7));

        Level l = Level.valueOf("MEDIUM");
        System.out.println(l + " ordinal=" + l.ordinal() + " compare=" + l.compareTo(Level.HIGH));

        Map<Level, Integer> counts = new EnumMap<>(Level.class);
        counts.put(Level.HIGH, 3);
        counts.put(Level.LOW, 1);
        System.out.println(counts);
    }
}
