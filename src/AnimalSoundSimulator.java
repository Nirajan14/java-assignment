// Custom Exception
class InvalidAnimalDataException extends Exception {
    public InvalidAnimalDataException(String msg) {
        super(msg);
    }
}

// Abstract Class
abstract class Animal {
    private String name;

    public Animal(String name) throws InvalidAnimalDataException {
        if (name == null || name.trim().isEmpty())
            throw new InvalidAnimalDataException("Animal name cannot be empty!");
        this.name = name;
    }

    public String getName() { return name; }

    public abstract void makeSound();
}

// Dog Class
class Dog extends Animal {
    public Dog(String name) throws InvalidAnimalDataException {
        super(name);
    }
    public void makeSound() {
        System.out.println(getName() + " says: Woof Woof!");
    }
}

// Cat Class
class Cat extends Animal {
    public Cat(String name) throws InvalidAnimalDataException {
        super(name);
    }
    public void makeSound() {
        System.out.println(getName() + " says: Meow!");
    }
}

// Cow Class
class Cow extends Animal {
    public Cow(String name) throws InvalidAnimalDataException {
        super(name);
    }
    public void makeSound() {
        System.out.println(getName() + " says: Moo!");
    }
}

// Main
public class AnimalSoundSimulator {
    // Polymorphism method
    public static void playSound(Animal a) {
        a.makeSound();
    }

    public static void main(String[] args) {
        try {
            Animal dog = new Dog("Buddy");
            Animal cat = new Cat("Kitty");
            Animal cow = new Cow("Daisy");

            playSound(dog);
            playSound(cat);
            playSound(cow);

        } catch (InvalidAnimalDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
