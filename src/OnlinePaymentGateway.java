// Custom Exception
class PaymentException extends Exception {
    public PaymentException(String msg) {
        super(msg);
    }
}

// Abstract Class
abstract class Payment {
    private double amount;

    public Payment(double amount) throws PaymentException {
        if (amount <= 0) throw new PaymentException("Amount must be positive!");
        this.amount = amount;
    }

    public double getAmount() { return amount; }

    public abstract void processPayment() throws PaymentException;
}

// CreditCard Payment
class CreditCard extends Payment {
    private String cardNumber;

    public CreditCard(double amount, String cardNumber) throws PaymentException {
        super(amount);
        if (cardNumber == null || cardNumber.length() < 8)
            throw new PaymentException("Invalid Credit Card Number!");
        this.cardNumber = cardNumber;
    }

    public void processPayment() {
        System.out.println("Processing Credit Card payment of $" + getAmount() +
                " using Card: " + cardNumber);
    }
}

// UPI Payment
class UPI extends Payment {
    private String upiId;

    public UPI(double amount, String upiId) throws PaymentException {
        super(amount);
        if (upiId == null || !upiId.contains("@"))
            throw new PaymentException("Invalid UPI ID!");
        this.upiId = upiId;
    }

    public void processPayment() {
        System.out.println("Processing UPI payment of $" + getAmount() +
                " via UPI ID: " + upiId);
    }
}

// NetBanking Payment
class NetBanking extends Payment {
    private String username;

    public NetBanking(double amount, String username) throws PaymentException {
        super(amount);
        if (username == null || username.trim().isEmpty())
            throw new PaymentException("Invalid NetBanking Username!");
        this.username = username;
    }

    public void processPayment() {
        System.out.println("Processing NetBanking payment of $" + getAmount() +
                " for user: " + username);
    }
}

// Main
public class OnlinePaymentGateway {
    public static void main(String[] args) {
        try {
            Payment p1 = new CreditCard(500, "12345678");
            Payment p2 = new UPI(300, "user@upi");
            Payment p3 = new NetBanking(1000, "john_doe");

            // Polymorphism in action
            p1.processPayment();
            p2.processPayment();
            p3.processPayment();

        } catch (PaymentException e) {
            System.out.println("Payment Error: " + e.getMessage());
        }
    }
}
