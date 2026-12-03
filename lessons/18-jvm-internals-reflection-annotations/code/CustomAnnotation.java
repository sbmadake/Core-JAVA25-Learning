import java.lang.annotation.*;
import java.lang.reflect.Method;

public class CustomAnnotation {
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    @interface MyTest {
        String name() default "";
        boolean enabled() default true;
    }

    static class Calculator {
        @MyTest(name = "adds correctly")
        public void testAdd() { if (1 + 1 != 2) throw new AssertionError("math is broken"); }

        @MyTest(name = "fails on purpose")
        public void testFail() { throw new AssertionError("expected failure"); }

        @MyTest(enabled = false)
        public void testSkipped() {}

        public void helper() {}              // not annotated => ignored
    }

    public static void main(String[] args) throws Exception {
        int pass = 0, fail = 0, skip = 0;
        Object target = new Calculator();
        for (Method m : Calculator.class.getDeclaredMethods()) {
            MyTest t = m.getAnnotation(MyTest.class);
            if (t == null) continue;
            if (!t.enabled()) { skip++; continue; }
            try {
                m.invoke(target);
                pass++;
                System.out.println("PASS " + (t.name().isEmpty() ? m.getName() : t.name()));
            } catch (java.lang.reflect.InvocationTargetException e) {
                fail++;
                System.out.println("FAIL " + t.name() + " -> " + e.getCause().getMessage());
            }
        }
        System.out.printf("passed=%d failed=%d skipped=%d%n", pass, fail, skip);
    }
}
