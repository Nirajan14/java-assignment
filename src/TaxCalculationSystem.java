// Custom Exception
class InvalidIncomeException extends Exception {
    public InvalidIncomeException(String msg) {
        super(msg);
    }
}

// Abstract Class
abstract class TaxPayer {
    private double income;

    public TaxPayer(double income) throws InvalidIncomeException {
        if (income < 0) throw new InvalidIncomeException("Income cannot be negative!");
        this.income = income;
    }

    public double getIncome() { return income; }

    public abstract double calculateTax(); // Polymorphic method

    public void displayTaxInfo() {
        System.out.println(this.getClass().getSimpleName() +
                " - Income: $" + getIncome() +
                ", Tax: $" + calculateTax());
    }
}

// Individual Class
class Individual extends TaxPayer {
    public Individual(double income) throws InvalidIncomeException {
        super(income);
    }

    @Override
    public double calculateTax() {
        return getIncome() * 0.10; // 10% tax
    }
}

// Business Class
class Business extends TaxPayer {
    public Business(double income) throws InvalidIncomeException {
        super(income);
    }

    @Override
    public double calculateTax() {
        return getIncome() * 0.20; // 20% tax
    }
}

// Freelancer Class
class Freelancer extends TaxPayer {
    public Freelancer(double income) throws InvalidIncomeException {
        super(income);
    }

    @Override
    public double calculateTax() {
        return getIncome() * 0.15; // 15% tax
    }
}

// Main
public class TaxCalculationSystem {
    public static void main(String[] args) {
        try {
            TaxPayer[] taxpayers = {
                    new Individual(50000),
                    new Business(200000),
                    new Freelancer(80000)
            };

            // Polymorphism
            for (TaxPayer t : taxpayers) {
                t.displayTaxInfo();
            }

        } catch (InvalidIncomeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
