import java.util.Arrays;

public class Methods {
    static int add(int a, int b) { return a + b; }
    static double add(double a, double b) { return a + b; }
    static int add(int... nums) {
        int s = 0;
        for (int n : nums) s += n;
        return s;
    }

    static void changePrimitive(int x) { x = 99; }
    static void changeArray(int[] arr) { arr[0] = 99; }
    static void reassign(int[] arr) { arr = new int[]{-1}; }

    public static void main(String[] args) {
        System.out.println(add(1, 2) + " " + add(1.5, 2.5) + " " + add(1, 2, 3, 4));

        int n = 1;
        changePrimitive(n);
        int[] arr = {1, 2};
        changeArray(arr);
        System.out.println(n + " " + Arrays.toString(arr));
        reassign(arr);
        System.out.println(Arrays.toString(arr) + "  <- caller's reference unchanged");
    }
}
