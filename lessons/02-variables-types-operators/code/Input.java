// @skip-ci (reads from keyboard)
import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.hasNextLine() ? sc.nextLine() : "friend";
        System.out.print("Enter your age: ");
        int age = sc.hasNextInt() ? sc.nextInt() : 0;
        System.out.printf("Hello %s, next year you will be %d.%n", name, age + 1);
    }
}
