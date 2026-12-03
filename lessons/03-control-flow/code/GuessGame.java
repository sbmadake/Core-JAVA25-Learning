import java.util.Random;

public class GuessGame {
    public static void main(String[] args) {
        Random rnd = new Random(42);          // seeded => reproducible
        int secret = rnd.nextInt(100) + 1;
        int low = 1, high = 100, tries = 0;
        // computer plays using binary search
        while (true) {
            int guess = (low + high) / 2;
            tries++;
            System.out.println("Guess " + tries + ": " + guess);
            if (guess == secret) { System.out.println("Found " + secret + "!"); break; }
            if (guess < secret) low = guess + 1; else high = guess - 1;
        }
    }
}
