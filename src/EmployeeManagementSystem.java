// Custom Exception for Invalid Salary
class InvalidSalaryException extends Exception {
    public InvalidSalaryException(String message) {
        super(message);
    }
}

// Abstract Class
abstract class Employee {
    private String name;
    private int id;
    private double baseSalary;

    // Constructor
    public Employee(String name, int id, double baseSalary) throws InvalidSalaryException {
        if (baseSalary < 0) {
            throw new InvalidSalaryException("Salary cannot be negative!");
        }
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;
    }

    // Encapsulation - Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) throws InvalidSalaryException {
        if (baseSalary < 0) {
            throw new InvalidSalaryException("Salary cannot be negative!");
        }
        this.baseSalary = baseSalary;
    }

    // Abstract method for salary calculation
    public abstract double calculateSalary();

    // Display employee info
    public void displayInfo() {
        System.out.println("ID: " + id + ", Name: " + name + ", Base Salary: " + baseSalary);
    }
}

// Manager Class
class Manager extends Employee {
    private double bonus;

    public Manager(String name, int id, double baseSalary, double bonus) throws InvalidSalaryException {
        super(name, id, baseSalary);
        if (bonus < 0) {
            throw new InvalidSalaryException("Bonus cannot be negative!");
        }
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + bonus;
    }
}

// Developer Class
class Developer extends Employee {
    private double overtimePay;

    public Developer(String name, int id, double baseSalary, double overtimePay) throws InvalidSalaryException {
        super(name, id, baseSalary);
        if (overtimePay < 0) {
            throw new InvalidSalaryException("Overtime pay cannot be negative!");
        }
        this.overtimePay = overtimePay;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + overtimePay;
    }
}

// Main Class
public class EmployeeManagementSystem {
    public static void main(String[] args) {
        try {
            Employee emp1 = new Manager("Alice", 101, 50000, 10000);
            Employee emp2 = new Developer("Bob", 102, 40000, 5000);

            emp1.displayInfo();
            System.out.println("Total Salary: " + emp1.calculateSalary());

            emp2.displayInfo();
            System.out.println("Total Salary: " + emp2.calculateSalary());

        } catch (InvalidSalaryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
