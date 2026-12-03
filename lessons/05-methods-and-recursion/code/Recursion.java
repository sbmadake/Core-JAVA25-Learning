import java.util.*;

public class Recursion {
    static long factorial(int n) { return n <= 1 ? 1 : n * factorial(n - 1); }

    static final Map<Integer, Long> memo = new HashMap<>();
    static long fib(int n) {
        if (n < 2) return n;
        // NOTE: do not use computeIfAbsent with a recursive call - HashMap throws
        // ConcurrentModificationException. Check, compute, then put.
        Long cached = memo.get(n);
        if (cached != null) return cached;
        long result = fib(n - 1) + fib(n - 2);
        memo.put(n, result);
        return result;
    }

    static int gcd(int a, int b) { return b == 0 ? a : gcd(b, a % b); }

    static void hanoi(int n, char from, char to, char via, List<String> moves) {
        if (n == 0) return;
        hanoi(n - 1, from, via, to, moves);
        moves.add(from + "->" + to);
        hanoi(n - 1, via, to, from, moves);
    }

    static void permute(String prefix, String rest, List<String> out) {
        if (rest.isEmpty()) { out.add(prefix); return; }
        for (int i = 0; i < rest.length(); i++)
            permute(prefix + rest.charAt(i), rest.substring(0, i) + rest.substring(i + 1), out);
    }

    public static void main(String[] args) {
        System.out.println("5! = " + factorial(5));
        System.out.println("fib(50) = " + fib(50));
        System.out.println("gcd(48,18) = " + gcd(48, 18));

        List<String> moves = new ArrayList<>();
        hanoi(3, 'A', 'C', 'B', moves);
        System.out.println(moves.size() + " moves: " + moves);

        List<String> perms = new ArrayList<>();
        permute("", "abc", perms);
        System.out.println(perms);
    }
}
