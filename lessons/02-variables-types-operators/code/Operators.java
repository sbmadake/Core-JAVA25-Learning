public class Operators {
    public static void main(String[] args) {
        int a = 10, b = 3;
        System.out.println("a / b = " + a / b);
        System.out.println("a % b = " + a % b);
        System.out.println("a / (double) b = " + a / (double) b);

        int x = 5;
        System.out.println("x++ = " + x++ + ", now " + x);
        System.out.println("++x = " + ++x);

        boolean r = a > b && b > 0 || false;
        System.out.println("logical: " + r);

        String size = a > 5 ? "big" : "small";
        System.out.println("ternary: " + size);

        System.out.println("bitwise 5 & 3 = " + (5 & 3) + ", 5 | 3 = " + (5 | 3) + ", 5 ^ 3 = " + (5 ^ 3));
        System.out.println("1 << 4 = " + (1 << 4));
        System.out.println("-16 >> 2 = " + (-16 >> 2) + ", -16 >>> 28 = " + (-16 >>> 28));

        // compound assignment hides a cast
        byte small = 10;
        small += 5;
        System.out.println(small);
    }
}
