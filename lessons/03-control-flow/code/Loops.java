import java.util.List;

public class Loops {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) System.out.print(i + " ");
        System.out.println();

        int n = 3;
        while (n > 0) System.out.print(n-- + " ");
        System.out.println("liftoff");

        int k = 0;
        do { System.out.print("run-once "); } while (k > 0);
        System.out.println();

        for (String s : List.of("a", "b", "c")) System.out.print(s + " ");
        System.out.println();

        // break / continue
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) continue;
            if (i > 7) break;
            System.out.print(i + " ");
        }
        System.out.println();

        // labelled break
        outer:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i * j == 4) break outer;
                System.out.print(i * j + " ");
            }
        }
        System.out.println();

        // FizzBuzz
        for (int i = 1; i <= 15; i++) {
            System.out.print(i % 15 == 0 ? "FizzBuzz " : i % 3 == 0 ? "Fizz " : i % 5 == 0 ? "Buzz " : i + " ");
        }
        System.out.println();
    }
}
