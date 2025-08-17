// Custom Exception
class InvalidShapeException extends Exception {
    public InvalidShapeException(String msg) {
        super(msg);
    }
}

// Abstract Class
abstract class Shape {
    public abstract double calculateArea();
}

// Circle Class
class Circle extends Shape {
    private double radius;
    public Circle(double radius) throws InvalidShapeException {
        if (radius < 0) throw new InvalidShapeException("Radius cannot be negative!");
        this.radius = radius;
    }
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

// Rectangle Class
class Rectangle extends Shape {
    private double length, width;
    public Rectangle(double length, double width) throws InvalidShapeException {
        if (length < 0 || width < 0) throw new InvalidShapeException("Length/Width cannot be negative!");
        this.length = length;
        this.width = width;
    }
    public double calculateArea() {
        return length * width;
    }
}

// Main
public class ShapeTest {
    public static void main(String[] args) {
        try {
            Shape c = new Circle(5);
            Shape r = new Rectangle(4, 6);
            System.out.println("Circle Area: " + c.calculateArea());
            System.out.println("Rectangle Area: " + r.calculateArea());
        } catch (InvalidShapeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
