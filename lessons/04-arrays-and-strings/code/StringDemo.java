import java.util.Arrays;

public class StringDemo {
    static boolean isPalindrome(String s) {
        String t = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        return new StringBuilder(t).reverse().toString().equals(t);
    }

    public static void main(String[] args) {
        String s = "  Hello, Java World  ";
        System.out.println("[" + s.strip() + "] length=" + s.length());
        System.out.println(s.toUpperCase() + "|" + s.contains("Java") + "|" + s.indexOf("Java"));
        System.out.println(String.join("-", "a", "b", "c"));
        System.out.println(Arrays.toString("a,b,,c".split(",")));

        String a = "java", b = "java", c = new String("java");
        System.out.println("a==b " + (a == b) + ", a==c " + (a == c) + ", a.equals(c) " + a.equals(c));

        System.out.println(isPalindrome("A man, a plan, a canal: Panama"));

        String json = """
            {
              "name": "Duke",
              "age": 30
            }
            """;
        System.out.print(json);
        System.out.println("%s is %d years old".formatted("Duke", 30));
        System.out.printf("%.2f | %5d | %-8s|%n", 3.14159, 42, "left");

        // word frequency
        var freq = new java.util.TreeMap<String, Integer>();
        for (String w : "to be or not to be".split(" ")) freq.merge(w, 1, Integer::sum);
        System.out.println(freq);
    }
}
