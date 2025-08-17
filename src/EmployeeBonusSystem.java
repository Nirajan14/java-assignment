// Custom Exception
class InvalidSalaryDataException extends Exception {
    public InvalidSalaryDataException(String msg) {
        super(msg);
    }
}

// Base Class
class EmployeeNew {
    private String name;
    private double salary;

    public EmployeeNew(String name, double salary) throws InvalidSalaryDataException {
        if (name == null || name.trim().isEmpty())
            throw new InvalidSalaryDataException("Name cannot be empty!");
        if (salary <= 0)
            throw new InvalidSalaryDataException("Salary must be positive!");
        this.name = name;
        this.salary = salary;
    }

    public String getName() { return name; }
    public double getSalary() { return salary; }

    // Polymorphic method
    public double calculateBonus() {
        return 0; // default (no bonus)
    }

    public void displayInfo() {
        System.out.println("Employee: " + name + ", Salary: " + salary + ", Bonus: " + calculateBonus());
    }
}

// PermanentEmployee Class
class PermanentEmployee extends EmployeeNew {
    public PermanentEmployee(String name, double salary) throws InvalidSalaryDataException {
        super(name, salary);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.20; // 20% bonus
    }
}

// ContractEmployee Class
class ContractEmployee extends EmployeeNew {
    public ContractEmployee(String name, double salary) throws InvalidSalaryDataException {
        super(name, salary);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.10; // 10% bonus
    }
}

// Main
public class EmployeeBonusSystem {
    public static void main(String[] args) {
        try {
            EmployeeNew e1 = new PermanentEmployee("Alice", 50000);
            EmployeeNew e2 = new ContractEmployee("Bob", 30000);

            e1.displayInfo();
            e2.displayInfo();

        } catch (InvalidSalaryDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
