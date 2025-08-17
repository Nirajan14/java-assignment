// Custom Exception
class InvalidShapeDataException extends Exception {
    public InvalidShapeDataException(String msg) {
        super(msg);
    }
}

// Abstract Base Class
abstract class ShapeNew {
    private String name;

    public ShapeNew(String name) throws InvalidShapeDataException {
        if (name == null || name.trim().isEmpty())
            throw new InvalidShapeDataException("Shape name cannot be empty!");
        this.name = name;
    }

    public String getName() { return name; }

    public abstract void draw();
}

// Circle Class
class CircleNew extends ShapeNew {
    private double radius;
    public CircleNew(double radius) throws InvalidShapeDataException {
        super("Circle");
        if (radius <= 0) throw new InvalidShapeDataException("Radius must be positive!");
        this.radius = radius;
    }
    public void draw() {
        System.out.println(getName() + " with radius " + radius + " is drawn.");
    }
}

// Square Class
class Square extends ShapeNew {
    private double side;
    public Square(double side) throws InvalidShapeDataException {
        super("Square");
        if (side <= 0) throw new InvalidShapeDataException("Side must be positive!");
        this.side = side;
    }
    public void draw() {
        System.out.println(getName() + " with side " + side + " is drawn.");
    }
}

// Triangle Class
class Triangle extends ShapeNew {
    private double base, height;
    public Triangle(double base, double height) throws InvalidShapeDataException {
        super("Triangle");
        if (base <= 0 || height <= 0) throw new InvalidShapeDataException("Base/Height must be positive!");
        this.base = base;
        this.height = height;
    }
    public void draw() {
        System.out.println(getName() + " with base " + base + " and height " + height + " is drawn.");
    }
}

// Main
public class ShapeDrawer {
    public static void main(String[] args) {
        try {
            ShapeNew[] shapes = {
                    new CircleNew(5),
                    new Square(4),
                    new Triangle(3, 6)
            };

            // Polymorphism
            for (ShapeNew s : shapes) {
                s.draw();
            }
        } catch (InvalidShapeDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
