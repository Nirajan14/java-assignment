// Custom Exception
class InvalidCalculationException extends Exception {
    public InvalidCalculationException(String msg) {
        super(msg);
    }
}

// Calculator Class
class Calculator {
    private double lastResult;

    public Calculator() {
        lastResult = 0;
    }

    public double getLastResult() {
        return lastResult;
    }

    // Overloaded add
    public double add(double a, double b) {
        lastResult = a + b;
        return lastResult;
    }
    public double add(int a, int b) {
        lastResult = a + b;
        return lastResult;
    }

    // Overloaded subtract
    public double subtract(double a, double b) {
        lastResult = a - b;
        return lastResult;
    }
    public double subtract(int a, int b) {
        lastResult = a - b;
        return lastResult;
    }

    // Overloaded multiply
    public double multiply(double a, double b) {
        lastResult = a * b;
        return lastResult;
    }
    public double multiply(int a, int b) {
        lastResult = a * b;
        return lastResult;
    }

    // Overloaded divide with exception handling
    public double divide(double a, double b) throws InvalidCalculationException {
        if (b == 0) throw new InvalidCalculationException("Division by zero!");
        lastResult = a / b;
        return lastResult;
    }
    public double divide(int a, int b) throws InvalidCalculationException {
        if (b == 0) throw new InvalidCalculationException("Division by zero!");
        lastResult = (double) a / b;
        return lastResult;
    }
}

// Main
public class CalculatorTest {
    public static void main(String[] args) {
        try {
            Calculator calc = new Calculator();
            System.out.println("Add: " + calc.add(5, 3));
            System.out.println("Subtract: " + calc.subtract(10.5, 2.5));
            System.out.println("Multiply: " + calc.multiply(4, 5));
            System.out.println("Divide: " + calc.divide(10, 2));
            System.out.println("Last Result: " + calc.getLastResult());
        } catch (InvalidCalculationException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
