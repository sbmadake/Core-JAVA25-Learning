import java.util.List;

public class Shapes {
    static abstract class Shape {
        private final String name;
        Shape(String name) { this.name = name; }
        abstract double area();
        public String toString() { return String.format("%s(area=%.2f)", name, area()); }
    }

    static class Circle extends Shape {
        private final double r;
        Circle(double r) { super("Circle"); this.r = r; }
        @Override double area() { return Math.PI * r * r; }
    }

    static class Rectangle extends Shape {
        protected final double w, h;
        Rectangle(double w, double h) { this("Rectangle", w, h); }
        protected Rectangle(String name, double w, double h) { super(name); this.w = w; this.h = h; }
        @Override double area() { return w * h; }
    }

    static class Square extends Rectangle {
        Square(double s) { super("Square", s, s); }
    }

    public static void main(String[] args) {
        List<Shape> shapes = List.of(new Circle(1), new Rectangle(2, 3), new Square(4));
        double total = 0;
        for (Shape s : shapes) {          // polymorphism
            System.out.println(s);
            total += s.area();
        }
        System.out.printf("Total area: %.2f%n", total);

        Shape s = shapes.get(0);
        if (s instanceof Circle c) System.out.println("It is a circle: " + c);
    }
}
