import java.util.Scanner;

// Abstract class
abstract class GameCharacter {
    abstract void attack(int attributeValue);
    abstract void defend(int defense);
}

// Warrior class
class Warrior extends GameCharacter {

    @Override
    void attack(int strength) {
        int damage = strength * 3;
        System.out.println("Warrior attacks with strength!");
        System.out.println("Attack damage: " + damage);
    }

    @Override
    void defend(int defense) {
        System.out.println("Warrior boosts defense by " + defense + " points!");
    }
}

// Wizard class
class Wizard extends GameCharacter {

    @Override
    void attack(int magicPower) {
        int damage = magicPower * 2;
        System.out.println("Wizard casts a magic attack!");
        System.out.println("Magic damage: " + damage);
    }

    @Override
    void defend(int defense) {
        System.out.println("Wizard creates a magical barrier with strength " + defense + "!");
    }
}

// Main class
public class MainWarrior {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose a character:");
        System.out.println("1. Warrior");
        System.out.println("2. Wizard");

        int choice = sc.nextInt();

        GameCharacter character;

        if (choice == 1) {
            character = new Warrior();
            System.out.print("Enter strength value: ");
        } else if (choice == 2) {
            character = new Wizard();
            System.out.print("Enter magic power value: ");
        } else {
            System.out.println("Invalid choice!");
            sc.close();
            return;
        }

        int value = sc.nextInt();

        // Perform actions
        character.attack(value);
        character.defend(10); // You can change this defense value as needed

        sc.close();
    }
}