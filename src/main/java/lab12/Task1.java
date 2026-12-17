package lab12;

enum Shape {
    SQUARE(4),
    RECTANGLE(4),
    CIRCLE(0),
    TRAPEZOID(4),
    RHOMBUS(4),
    TRIANGLE(3),
    OVAL(0),
    HEXAGON(6);

    private final int sides;

    Shape(int sides) {
        this.sides = sides;
    }

    public int getSides() {
        return sides;
    }
}

public class Task1 {
        public static void main(String[] args) {
            System.out.println("Shape Constants, Initial Values, and Ordinals:\n");
            for (Shape s : Shape.values()) {
                System.out.println(
                        "Constant: " + s +
                                " | Initial Value (sides): " + s.getSides() +
                                " | Ordinal: " + s.ordinal()
                );
            }
        }
}
