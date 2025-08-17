// Custom Exception
class InvalidPersonDataException extends Exception {
    public InvalidPersonDataException(String msg) {
        super(msg);
    }
}

// Abstract Class
abstract class Person {
    private String name;
    private int age;

    public Person(String name, int age) throws InvalidPersonDataException {
        if (name == null || name.trim().isEmpty()) throw new InvalidPersonDataException("Name cannot be empty!");
        if (age <= 0) throw new InvalidPersonDataException("Age must be positive!");
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }

    public abstract void displayInfo();
}

// Doctor Class
class Doctor extends Person {
    private String specialty;
    public Doctor(String name, int age, String specialty) throws InvalidPersonDataException {
        super(name, age);
        if (specialty == null || specialty.trim().isEmpty()) throw new InvalidPersonDataException("Specialty cannot be empty!");
        this.specialty = specialty;
    }
    public void displayInfo() {
        System.out.println("Doctor: " + getName() + ", Age: " + getAge() + ", Specialty: " + specialty);
    }
}

// Patient Class
class Patient extends Person {
    private String disease;
    public Patient(String name, int age, String disease) throws InvalidPersonDataException {
        super(name, age);
        if (disease == null || disease.trim().isEmpty()) throw new InvalidPersonDataException("Disease cannot be empty!");
        this.disease = disease;
    }
    public void displayInfo() {
        System.out.println("Patient: " + getName() + ", Age: " + getAge() + ", Disease: " + disease);
    }
}

// Main
public class HospitalTest {
    public static void main(String[] args) {
        try {
            Person d = new Doctor("Alice", 40, "Cardiology");
            Person p = new Patient("Bob", 30, "Flu");
            d.displayInfo();
            p.displayInfo();
        } catch (InvalidPersonDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
