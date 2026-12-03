public class Types {
    public static void main(String[] args) {
        byte b = 127;
        short s = 32_000;
        int i = 2_000_000_000;
        long l = 9_000_000_000L;
        float f = 3.14f;
        double d = 3.141592653589793;
        char c = 'J';
        boolean flag = true;

        System.out.println(b + " " + s + " " + i + " " + l);
        System.out.println(f + " " + d + " " + c + " " + flag);

        // overflow wraps around
        b++;
        System.out.println("byte overflow: " + b);
        System.out.println("int max + 1: " + (Integer.MAX_VALUE + 1));

        // casting
        double price = 99.99;
        int truncated = (int) price;
        System.out.println("truncated: " + truncated);
        System.out.println("(byte) 200 = " + (byte) 200);
        System.out.println("char + 1 = " + (char) (c + 1));

        // floating-point surprise
        System.out.println("0.1 + 0.2 = " + (0.1 + 0.2));

        // var and wrappers
        var name = "Duke";
        Integer boxed = 10;      // autoboxing
        int unboxed = boxed;     // auto-unboxing
        System.out.println(name + " " + boxed + " " + unboxed);
        System.out.println("Max long: " + Long.MAX_VALUE);
    }
}
