// Custom Exception for Invalid Vehicle Data
class InvalidVehicleDataException extends Exception {
    public InvalidVehicleDataException(String message) {
        super(message);
    }
}

// Abstract Superclass
abstract class Vehicle {
    private String brand;
    private double speed; // in km/h
    private double price; // in currency

    // Constructor
    public Vehicle(String brand, double speed, double price) throws InvalidVehicleDataException {
        if (speed < 0) {
            throw new InvalidVehicleDataException("Speed cannot be negative!");
        }
        if (price < 0) {
            throw new InvalidVehicleDataException("Price cannot be negative!");
        }
        this.brand = brand;
        this.speed = speed;
        this.price = price;
    }

    // Encapsulation - Getters/Setters
    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) throws InvalidVehicleDataException {
        if (speed < 0) {
            throw new InvalidVehicleDataException("Speed cannot be negative!");
        }
        this.speed = speed;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) throws InvalidVehicleDataException {
        if (price < 0) {
            throw new InvalidVehicleDataException("Price cannot be negative!");
        }
        this.price = price;
    }

    // Abstract method
    public abstract void displayInfo();
}

// Car Class
class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String brand, double speed, double price, int numberOfDoors) throws InvalidVehicleDataException {
        super(brand, speed, price);
        if (numberOfDoors <= 0) {
            throw new InvalidVehicleDataException("Number of doors must be greater than 0!");
        }
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public void displayInfo() {
        System.out.println("Car - Brand: " + getBrand() + ", Speed: " + getSpeed() + " km/h, Price: $" + getPrice() + ", Doors: " + numberOfDoors);
    }
}

// Bike Class
class Bike extends Vehicle {
    private boolean hasGear;

    public Bike(String brand, double speed, double price, boolean hasGear) throws InvalidVehicleDataException {
        super(brand, speed, price);
        this.hasGear = hasGear;
    }

    @Override
    public void displayInfo() {
        System.out.println("Bike - Brand: " + getBrand() + ", Speed: " + getSpeed() + " km/h, Price: $" + getPrice() + ", Has Gear: " + (hasGear ? "Yes" : "No"));
    }
}

// Main Class
public class VehicleTest {
    public static void main(String[] args) {
        try {
            Vehicle car1 = new Car("Toyota", 180, 25000, 4);
            Vehicle bike1 = new Bike("Yamaha", 120, 1500, true);

            car1.displayInfo();
            bike1.displayInfo();

        } catch (InvalidVehicleDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
