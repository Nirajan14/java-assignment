// Custom Exception
class InsuranceException extends Exception {
    public InsuranceException(String msg) {
        super(msg);
    }
}

// Abstract Class
abstract class InsurancePolicy {
    private int age;
    private double coverageAmount;

    public InsurancePolicy(int age, double coverageAmount) throws InsuranceException {
        if (age <= 0) throw new InsuranceException("Age must be positive!");
        if (coverageAmount <= 0) throw new InsuranceException("Coverage amount must be positive!");
        this.age = age;
        this.coverageAmount = coverageAmount;
    }

    public int getAge() { return age; }
    public double getCoverageAmount() { return coverageAmount; }

    public abstract double calculatePremium(); // Polymorphic method

    public void displayInfo() {
        System.out.println(this.getClass().getSimpleName() +
                " - Age: " + age +
                ", Coverage: $" + coverageAmount +
                ", Premium: $" + calculatePremium());
    }
}

// HealthInsurance Class
class HealthInsurance extends InsurancePolicy {
    public HealthInsurance(int age, double coverage) throws InsuranceException {
        super(age, coverage);
    }

    @Override
    public double calculatePremium() {
        return getCoverageAmount() * 0.05 + getAge() * 2;
    }
}

// LifeInsurance Class
class LifeInsurance extends InsurancePolicy {
    public LifeInsurance(int age, double coverage) throws InsuranceException {
        super(age, coverage);
    }

    @Override
    public double calculatePremium() {
        return getCoverageAmount() * 0.06 + getAge() * 3;
    }
}

// TravelInsurance Class
class TravelInsurance extends InsurancePolicy {
    public TravelInsurance(int age, double coverage) throws InsuranceException {
        super(age, coverage);
    }

    @Override
    public double calculatePremium() {
        return getCoverageAmount() * 0.03 + getAge() * 1.5;
    }
}

// Main
public class InsurancePolicySystem {
    public static void main(String[] args) {
        try {
            InsurancePolicy[] policies = {
                    new HealthInsurance(30, 50000),
                    new LifeInsurance(45, 100000),
                    new TravelInsurance(25, 20000)
            };

            // Polymorphism
            for (InsurancePolicy p : policies) {
                p.displayInfo();
            }

        } catch (InsuranceException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
