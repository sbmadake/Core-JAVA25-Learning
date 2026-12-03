import java.util.*;

public class OptionalDemo {
    record User(String name, String email) {}

    static Optional<User> find(int id) {
        return id == 1 ? Optional.of(new User("Asha", "asha@example.com")) : Optional.empty();
    }

    public static void main(String[] args) {
        System.out.println(find(1).map(User::email).orElse("no email"));
        System.out.println(find(2).map(User::email).orElse("no email"));

        find(1).ifPresentOrElse(u -> System.out.println("found " + u.name()), () -> System.out.println("none"));

        String domain = find(1).map(User::email).filter(e -> e.contains("@")).map(e -> e.split("@")[1]).orElseGet(() -> "unknown");
        System.out.println(domain);

        try {
            find(2).orElseThrow(() -> new NoSuchElementException("user 2 missing"));
        } catch (NoSuchElementException e) {
            System.out.println(e.getMessage());
        }
    }
}
