import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Person {
    private static int count = 0;          // shared by all objects
    private final String name;
    private int age;

    public Person(String name) { this(name, 0); }      // constructor chaining

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        count++;
    }

    public static int getCount() { return count; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public void birthday() { age++; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person p)) return false;       // pattern matching for instanceof
        return age == p.age && name.equals(p.name);
    }
    @Override public int hashCode() { return Objects.hash(name, age); }
    @Override public String toString() { return "Person{name=" + name + ", age=" + age + "}"; }

    public static void main(String[] args) {
        Person a = new Person("Asha", 30);
        Person b = new Person("Asha", 30);
        Person c = new Person("Ravi");
        System.out.println(a + " " + c);
        System.out.println("a==b " + (a == b) + ", a.equals(b) " + a.equals(b));
        Set<Person> set = new HashSet<>(Set.of(a));
        System.out.println("set contains b? " + set.contains(b));
        a.birthday();
        System.out.println("age now " + a.getAge() + ", persons created: " + Person.getCount());
    }
}
