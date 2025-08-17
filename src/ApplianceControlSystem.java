// Custom Exception
class InvalidApplianceStateException extends Exception {
    public InvalidApplianceStateException(String msg) {
        super(msg);
    }
}

// Abstract Class
abstract class Appliance {
    private String name;
    private boolean isOn;

    public Appliance(String name) throws InvalidApplianceStateException {
        if (name == null || name.trim().isEmpty())
            throw new InvalidApplianceStateException("Appliance name cannot be empty!");
        this.name = name;
        this.isOn = false; // default off
    }

    public String getName() { return name; }
    public boolean isOn() { return isOn; }
    protected void setOn(boolean state) { this.isOn = state; }

    public abstract void turnOn() throws InvalidApplianceStateException;
    public abstract void turnOff() throws InvalidApplianceStateException;
}

// Fan Class
class Fan extends Appliance {
    public Fan(String name) throws InvalidApplianceStateException {
        super(name);
    }
    public void turnOn() throws InvalidApplianceStateException {
        if (isOn()) throw new InvalidApplianceStateException(getName() + " is already ON!");
        setOn(true);
        System.out.println(getName() + " Fan is now ON.");
    }
    public void turnOff() throws InvalidApplianceStateException {
        if (!isOn()) throw new InvalidApplianceStateException(getName() + " is already OFF!");
        setOn(false);
        System.out.println(getName() + " Fan is now OFF.");
    }
}

// Light Class
class Light extends Appliance {
    public Light(String name) throws InvalidApplianceStateException {
        super(name);
    }
    public void turnOn() throws InvalidApplianceStateException {
        if (isOn()) throw new InvalidApplianceStateException(getName() + " is already ON!");
        setOn(true);
        System.out.println(getName() + " Light is now ON.");
    }
    public void turnOff() throws InvalidApplianceStateException {
        if (!isOn()) throw new InvalidApplianceStateException(getName() + " is already OFF!");
        setOn(false);
        System.out.println(getName() + " Light is now OFF.");
    }
}

// AC Class
class AC extends Appliance {
    public AC(String name) throws InvalidApplianceStateException {
        super(name);
    }
    public void turnOn() throws InvalidApplianceStateException {
        if (isOn()) throw new InvalidApplianceStateException(getName() + " is already ON!");
        setOn(true);
        System.out.println(getName() + " AC is now ON.");
    }
    public void turnOff() throws InvalidApplianceStateException {
        if (!isOn()) throw new InvalidApplianceStateException(getName() + " is already OFF!");
        setOn(false);
        System.out.println(getName() + " AC is now OFF.");
    }
}

// Main
public class ApplianceControlSystem {
    public static void main(String[] args) {
        try {
            Appliance[] appliances = {
                    new Fan("Ceiling"),
                    new Light("LED"),
                    new AC("Samsung")
            };

            // Polymorphism in action
            for (Appliance a : appliances) {
                a.turnOn();
                a.turnOff();
            }

        } catch (InvalidApplianceStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
