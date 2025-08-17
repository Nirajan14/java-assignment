// Custom Exception
class InvalidLoanAmountException extends Exception {
    public InvalidLoanAmountException(String msg) {
        super(msg);
    }
}

// Abstract Class
abstract class Loan {
    private double amount;

    public Loan(double amount) throws InvalidLoanAmountException {
        if (amount <= 0) throw new InvalidLoanAmountException("Loan amount must be positive!");
        this.amount = amount;
    }

    public double getAmount() { return amount; }

    public abstract double calculateInterest(); // Polymorphic method

    public void displayInfo() {
        System.out.println(this.getClass().getSimpleName() +
                " - Amount: $" + amount +
                ", Interest: $" + calculateInterest());
    }
}

// HomeLoan Class
class HomeLoan extends Loan {
    public HomeLoan(double amount) throws InvalidLoanAmountException {
        super(amount);
    }

    @Override
    public double calculateInterest() {
        return getAmount() * 0.06; // 6% interest
    }
}

// CarLoan Class
class CarLoan extends Loan {
    public CarLoan(double amount) throws InvalidLoanAmountException {
        super(amount);
    }

    @Override
    public double calculateInterest() {
        return getAmount() * 0.08; // 8% interest
    }
}

// EducationLoan Class
class EducationLoan extends Loan {
    public EducationLoan(double amount) throws InvalidLoanAmountException {
        super(amount);
    }

    @Override
    public double calculateInterest() {
        return getAmount() * 0.05; // 5% interest
    }
}

// Main
public class LoanProcessingSystem {
    public static void main(String[] args) {
        try {
            Loan[] loans = {
                    new HomeLoan(100000),
                    new CarLoan(50000),
                    new EducationLoan(30000)
            };

            // Polymorphism
            for (Loan l : loans) {
                l.displayInfo();
            }

        } catch (InvalidLoanAmountException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
