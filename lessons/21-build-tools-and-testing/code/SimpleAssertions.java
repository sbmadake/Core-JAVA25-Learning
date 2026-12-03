import java.util.function.Supplier;

/** A tiny home-made test framework - shows what JUnit does under the hood. */
public class SimpleAssertions {
    static int passed = 0, failed = 0;

    static void assertEquals(Object expected, Object actual, String name) {
        if (expected.equals(actual)) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name + " expected=" + expected + " actual=" + actual); }
    }

    static void assertThrows(Class<? extends Throwable> type, Runnable r, String name) {
        try { r.run(); failed++; System.out.println("FAIL " + name + " (nothing thrown)"); }
        catch (Throwable t) {
            if (type.isInstance(t)) { passed++; System.out.println("PASS " + name); }
            else { failed++; System.out.println("FAIL " + name + " wrong exception " + t); }
        }
    }

    static int divide(int a, int b) {
        if (b == 0) throw new IllegalArgumentException("zero");
        return a / b;
    }

    public static void main(String[] args) {
        assertEquals(5, divide(10, 2), "10/2");
        assertEquals(3, divide(10, 3), "integer division");
        assertThrows(IllegalArgumentException.class, () -> divide(1, 0), "divide by zero");
        assertEquals(99, divide(10, 2), "deliberately failing test");
        System.out.println("passed=" + passed + " failed=" + failed);
    }
}
