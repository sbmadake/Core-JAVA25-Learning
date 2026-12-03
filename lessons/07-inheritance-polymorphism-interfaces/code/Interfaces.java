public class Interfaces {
    interface Greeter {
        String name();
        default String greet() { return "Hello, " + name() + "!"; }   // default method
        static Greeter of(String n) { return () -> n; }               // static factory
    }

    interface Flyable { default String move() { return "flying"; } }
    interface Swimmable { default String move() { return "swimming"; } }

    static class Duck implements Flyable, Swimmable {
        @Override public String move() {                 // must resolve the conflict
            return Flyable.super.move() + " and " + Swimmable.super.move();
        }
    }

    interface Discount { double apply(double price); }

    static double checkout(double price, Discount d) { return d.apply(price); }

    public static void main(String[] args) {
        System.out.println(Greeter.of("Java").greet());
        System.out.println(new Duck().move());

        System.out.println(checkout(100, p -> p * 0.9));   // strategy via lambda
        System.out.println(checkout(100, p -> p - 20));
    }
}
