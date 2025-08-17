// Custom Exception
class NotificationException extends Exception {
    public NotificationException(String msg) {
        super(msg);
    }
}

// Abstract Class
abstract class Notification {
    private String recipient;

    public Notification(String recipient) throws NotificationException {
        if (recipient == null || recipient.trim().isEmpty())
            throw new NotificationException("Recipient cannot be empty!");
        this.recipient = recipient;
    }

    public String getRecipient() { return recipient; }

    public abstract void send() throws NotificationException;
}

// Email Notification
class EmailNotification extends Notification {
    private String subject;

    public EmailNotification(String recipient, String subject) throws NotificationException {
        super(recipient);
        if (subject == null || subject.trim().isEmpty())
            throw new NotificationException("Subject cannot be empty!");
        this.subject = subject;
    }

    public void send() {
        System.out.println("Sending Email to " + getRecipient() + " with subject: " + subject);
    }
}

// SMS Notification
class SMSNotification extends Notification {
    public SMSNotification(String recipient) throws NotificationException {
        super(recipient);
    }

    public void send() {
        System.out.println("Sending SMS to " + getRecipient());
    }
}

// Push Notification
class PushNotification extends Notification {
    private String appName;

    public PushNotification(String recipient, String appName) throws NotificationException {
        super(recipient);
        if (appName == null || appName.trim().isEmpty())
            throw new NotificationException("App name cannot be empty!");
        this.appName = appName;
    }

    public void send() {
        System.out.println("Sending Push Notification to " + getRecipient() + " via " + appName);
    }
}

// Main
public class NotificationSystem {
    public static void main(String[] args) {
        try {
            Notification n1 = new EmailNotification("alice@example.com", "Welcome");
            Notification n2 = new SMSNotification("9876543210");
            Notification n3 = new PushNotification("Bob", "MyApp");

            // Polymorphism
            Notification[] notifications = { n1, n2, n3 };
            for (Notification n : notifications) {
                n.send();
            }

        } catch (NotificationException e) {
            System.out.println("Notification Error: " + e.getMessage());
        }
    }
}
