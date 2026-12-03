import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;

public class NestedClasses {
    private int counter = 100;

    static class StaticNested { String hi() { return "static nested"; } }

    class Inner { int peek() { return counter; } }       // sees outer's private state

    public static void main(String[] args) {
        System.out.println(new StaticNested().hi());

        NestedClasses outer = new NestedClasses();
        NestedClasses.Inner in = outer.new Inner();
        System.out.println("inner sees " + in.peek());

        class Local { String id() { return "local class"; } }
        System.out.println(new Local().id());

        Runnable anon = new Runnable() {                 // anonymous class
            @Override public void run() { System.out.println("anonymous class"); }
        };
        anon.run();

        List<String> words = new ArrayList<>(List.of("kiwi", "fig", "banana"));
        words.sort(new Comparator<String>() {
            @Override public int compare(String a, String b) { return a.length() - b.length(); }
        });
        System.out.println(words);
        words.sort(Comparator.reverseOrder());           // modern equivalent
        System.out.println(words);
    }
}
