import java.util.*;
import java.util.function.Consumer;

public class Patterns {
    // 1. Singleton (enum = thread-safe, serialization-safe)
    enum AppConfig { INSTANCE; final String env = "prod"; }

    // 2. Factory
    interface Notifier { String send(String msg); }
    static class Email implements Notifier { public String send(String m) { return "EMAIL: " + m; } }
    static class Sms implements Notifier { public String send(String m) { return "SMS: " + m; } }
    static class NotifierFactory {
        static Notifier of(String type) {
            return switch (type) {
                case "email" -> new Email();
                case "sms" -> new Sms();
                default -> throw new IllegalArgumentException("unknown " + type);
            };
        }
    }

    // 3. Builder
    static final class Pizza {
        private final String size; private final List<String> toppings; private final boolean extraCheese;
        private Pizza(Builder b) { size = b.size; toppings = List.copyOf(b.toppings); extraCheese = b.extraCheese; }
        static Builder builder() { return new Builder(); }
        static class Builder {
            private String size = "medium"; private final List<String> toppings = new ArrayList<>(); private boolean extraCheese;
            Builder size(String s) { size = s; return this; }
            Builder topping(String t) { toppings.add(t); return this; }
            Builder extraCheese() { extraCheese = true; return this; }
            Pizza build() { return new Pizza(this); }
        }
        @Override public String toString() { return size + " pizza " + toppings + (extraCheese ? " + extra cheese" : ""); }
    }

    // 4. Strategy (lambda)
    interface PricingStrategy { double price(double base); }

    // 5. Observer
    static class EventBus {
        private final List<Consumer<String>> subscribers = new ArrayList<>();
        void subscribe(Consumer<String> s) { subscribers.add(s); }
        void publish(String event) { subscribers.forEach(s -> s.accept(event)); }
    }

    // 6. Decorator
    interface Coffee { double cost(); String desc(); }
    static class Plain implements Coffee { public double cost() { return 2; } public String desc() { return "coffee"; } }
    static class Milk implements Coffee {
        private final Coffee inner; Milk(Coffee c) { inner = c; }
        public double cost() { return inner.cost() + 0.5; } public String desc() { return inner.desc() + " + milk"; }
    }
    static class Sugar implements Coffee {
        private final Coffee inner; Sugar(Coffee c) { inner = c; }
        public double cost() { return inner.cost() + 0.2; } public String desc() { return inner.desc() + " + sugar"; }
    }

    // 7. Template method
    static abstract class Report {
        final String generate() { return header() + "|" + body() + "|" + footer(); }   // fixed skeleton
        String header() { return "REPORT"; }
        abstract String body();
        String footer() { return "END"; }
    }

    public static void main(String[] args) {
        System.out.println(AppConfig.INSTANCE.env);
        System.out.println(NotifierFactory.of("sms").send("hi"));
        System.out.println(Pizza.builder().size("large").topping("olives").topping("corn").extraCheese().build());

        PricingStrategy regular = p -> p, sale = p -> p * 0.8;
        System.out.println(regular.price(100) + " vs " + sale.price(100));

        EventBus bus = new EventBus();
        bus.subscribe(e -> System.out.println("logger got " + e));
        bus.subscribe(e -> System.out.println("mailer got " + e));
        bus.publish("order-created");

        Coffee c = new Sugar(new Milk(new Plain()));
        System.out.println(c.desc() + " = " + c.cost());

        Report r = new Report() { String body() { return "sales up 10%"; } };
        System.out.println(r.generate());
    }
}
