import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ImmutableDemo {
    private final String name;
    private final List<String> tags;

    public ImmutableDemo(String name, List<String> tags) {
        this.name = name;
        this.tags = Collections.unmodifiableList(new ArrayList<>(tags));   // defensive copy
    }

    public String name() { return name; }
    public List<String> tags() { return tags; }

    public static void main(String[] args) {
        List<String> original = new ArrayList<>(List.of("a", "b"));
        ImmutableDemo d = new ImmutableDemo("demo", original);
        original.add("c");                       // does not affect d
        System.out.println(d.tags());
        try { d.tags().add("x"); } catch (UnsupportedOperationException e) { System.out.println("cannot modify"); }
    }
}
