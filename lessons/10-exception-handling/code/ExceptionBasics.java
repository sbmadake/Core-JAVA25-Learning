public class ExceptionBasics {
    static int divide(int a, int b) { return a / b; }

    @SuppressWarnings("finally")
    static int finallyDemo() {
        try { return 1; } finally { System.out.println("finally always runs"); }
    }

    public static void main(String[] args) {
        try {
            System.out.println(divide(10, 0));
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("cleanup");
        }

        try {
            Object o = "text";
            Integer i = (Integer) o;
        } catch (ClassCastException | NullPointerException e) {      // multi-catch
            System.out.println("Multi-catch: " + e.getClass().getSimpleName());
        }

        try {
            String s = null;
            s.length();
        } catch (NullPointerException e) {
            System.out.println("Helpful NPE: " + e.getMessage());
        }

        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(finallyDemo());
    }
}
