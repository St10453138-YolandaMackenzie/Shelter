package shelter;

/**
 * Shelter Main class
 */
public class Shelter {
    public static void main(String[] args) {
        // Create Dog and Cat
        Dog buddy = new Dog("Buddy", 3);
        Cat whiskers = new Cat("Whiskers", 2);

        // Make sounds
        System.out.println(buddy.getName() + " says:");
        buddy.makeSound();
        System.out.println(whiskers.getName() + " says:");
        whiskers.makeSound();

        // Adoption check
        System.out.println("\nIs " + buddy.getName() + " adopted? " + buddy.isAdopted());
        buddy.adopt();
        System.out.println("After adoption, is " + buddy.getName() + " adopted? " + buddy.isAdopted());

        System.out.println("Is " + whiskers.getName() + " adopted? " + whiskers.isAdopted());
    }
}
