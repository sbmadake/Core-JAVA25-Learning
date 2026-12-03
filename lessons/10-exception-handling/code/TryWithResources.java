public class TryWithResources {
    static class Res implements AutoCloseable {
        private final String name;
        Res(String name) { this.name = name; System.out.println("open " + name); }
        void use() { System.out.println("use " + name); }
        @Override public void close() { System.out.println("close " + name); }
    }

    public static void main(String[] args) {
        try (Res a = new Res("A"); Res b = new Res("B")) {      // closed in reverse order
            a.use();
            b.use();
            throw new IllegalStateException("boom");
        } catch (IllegalStateException e) {
            System.out.println("handled " + e.getMessage());
        }
    }
}
