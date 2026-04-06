public class Trainer extends ZooEmployee {

    public Trainer(int id, String name, int experienceLevel) {
        super(id, name, experienceLevel, "Trainer");
    }

    public void trainAnimal(Animal animal) {
        System.out.printf("Animal %s is getting trained by %s:\n", animal.getName(), this.getName());
        animal.move();
        animal.makeSound();
    }
}