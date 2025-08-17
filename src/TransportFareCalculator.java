// Custom Exception
class FareException extends Exception {
    public FareException(String msg) {
        super(msg);
    }
}

// Base Class
class Transport {
    private double distance; // in km

    public Transport(double distance) throws FareException {
        if (distance <= 0) throw new FareException("Distance must be positive!");
        this.distance = distance;
    }

    public double getDistance() { return distance; }

    public double calculateFare() throws FareException {
        return 0; // default
    }
}

// Bus Class
class Bus extends Transport {
    private final double RATE_PER_KM = 1.5;

    public Bus(double distance) throws FareException {
        super(distance);
    }

    @Override
    public double calculateFare() {
        return getDistance() * RATE_PER_KM;
    }
}

// Train Class
class Train extends Transport {
    private final double RATE_PER_KM = 2.0;

    public Train(double distance) throws FareException {
        super(distance);
    }

    @Override
    public double calculateFare() {
        return getDistance() * RATE_PER_KM;
    }
}

// Taxi Class
class Taxi extends Transport {
    private final double RATE_PER_KM = 3.5;

    public Taxi(double distance) throws FareException {
        super(distance);
    }

    @Override
    public double calculateFare() {
        return getDistance() * RATE_PER_KM;
    }
}

// Main
public class TransportFareCalculator {
    public static void main(String[] args) {
        try {
            Transport[] transports = {
                    new Bus(10),
                    new Train(15),
                    new Taxi(8)
            };

            // Polymorphism
            for (Transport t : transports) {
                System.out.println(t.getClass().getSimpleName() + " fare for " + t.getDistance() + " km: $" + t.calculateFare());
            }

        } catch (FareException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
