public class Lion extends Animal {

    public Lion(String name, int age, double weight, int hungerLevel, String location) {
        super(name, DietType.CARNIVORE, age, weight, hungerLevel, location);
    }

    @Override
    public void makeSound() {
        System.out.println("ROAARR!");
    }

    @Override
    public void move() {
        System.out.printf("%s prowls gracefully through its enclosure.\n", getName());
    }
}