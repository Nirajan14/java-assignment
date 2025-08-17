// Custom Exception
class CharacterException extends Exception {
    public CharacterException(String msg) {
        super(msg);
    }
}

// Abstract Class
abstract class Character {
    private String name;
    private int health;
    private String weapon;

    public Character(String name, int health, String weapon) throws CharacterException {
        if (name == null || name.trim().isEmpty())
            throw new CharacterException("Name cannot be empty!");
        if (health <= 0)
            throw new CharacterException("Health must be positive!");
        if (weapon == null || weapon.trim().isEmpty())
            throw new CharacterException("Weapon cannot be empty!");
        this.name = name;
        this.health = health;
        this.weapon = weapon;
    }

    public String getName() { return name; }
    public int getHealth() { return health; }
    public String getWeapon() { return weapon; }

    public abstract void attack(); // Polymorphic method
}

// Warrior Class
class Warrior extends Character {
    public Warrior(String name, int health, String weapon) throws CharacterException {
        super(name, health, weapon);
    }

    @Override
    public void attack() {
        System.out.println(getName() + " attacks with " + getWeapon() + " (Warrior style).");
    }
}

// Mage Class
class Mage extends Character {
    public Mage(String name, int health, String weapon) throws CharacterException {
        super(name, health, weapon);
    }

    @Override
    public void attack() {
        System.out.println(getName() + " casts a spell with " + getWeapon() + " (Mage style).");
    }
}

// Archer Class
class Archer extends Character {
    public Archer(String name, int health, String weapon) throws CharacterException {
        super(name, health, weapon);
    }

    @Override
    public void attack() {
        System.out.println(getName() + " shoots an arrow with " + getWeapon() + " (Archer style).");
    }
}

// Main
public class GameCharacterSystem {
    public static void main(String[] args) {
        try {
            Character[] characters = {
                    new Warrior("Thor", 100, "Hammer"),
                    new Mage("Gandalf", 80, "Staff"),
                    new Archer("Legolas", 90, "Bow")
            };

            // Polymorphism
            for (Character c : characters) {
                c.attack();
            }

        } catch (CharacterException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
