public class Feeder extends ZooEmployee {

    public Feeder(int id, String name, int experienceLevel) {
        super(id, name, experienceLevel, "Feeder");
    }

    public void feedAnimal(Animal animal, Food food) {
        // TODO: Check if experience == 1 and animal is Carnivore -> REJECT.
        // Otherwise -> animal.feed(food)
        if(this.getExperienceLevel() == 1 && animal.getDietType() == DietType.CARNIVORE) {
            System.out.printf("Action rejected, employee %s doesn't have enough experience to feed animal %s!\n", this.getName(), animal.getName());
        }
        else {
            animal.feed(food);
        }
    }
}