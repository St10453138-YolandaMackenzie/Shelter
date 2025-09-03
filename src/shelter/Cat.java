package shelter;

/**
 * Cat extends Animal and implements Adoptable
 */
public class Cat extends Animal implements Adoptable {
    private boolean adopted = false;

    public Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("Meow!");
    }

    @Override
    public boolean isAdopted() {
        return adopted;
    }

    @Override
    public void adopt() {
        adopted = true;
    }
}
