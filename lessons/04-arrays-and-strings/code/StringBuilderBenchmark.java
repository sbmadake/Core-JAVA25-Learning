public class StringBuilderBenchmark {
    public static void main(String[] args) {
        int n = 20_000;

        long t1 = System.nanoTime();
        String s = "";
        for (int i = 0; i < n; i++) s += i;
        long t2 = System.nanoTime();

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append(i);
        long t3 = System.nanoTime();

        System.out.println("String +=      : " + (t2 - t1) / 1_000_000 + " ms");
        System.out.println("StringBuilder  : " + (t3 - t2) / 1_000_000 + " ms");
        System.out.println(s.length() == sb.length());
    }
}
