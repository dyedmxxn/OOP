public class Elephant extends Animal {

    public Elephant(String name, int age, double weight, int hungerLevel, String location) {
        super(name, DietType.HERBIVORE, age, weight, hungerLevel, location);
    }

    @Override
    public void makeSound() {
        //https://media.tenor.com/N0Gm5H5IkKMAAAAe/address-me.png
        System.out.println("Address me...");
    }

    @Override
    public void move() {
        System.out.printf("%s stomps slowly and heavily across the ground.\n", getName());
    }
}