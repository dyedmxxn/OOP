public class Main {
    public static void main(String[] args) {
        System.out.println("========= ZOO =========");
        Zoo myZoo = new Zoo();

        Food steak = new Food("Raw Beef Steak", FoodType.MEAT, 40);
        Food leaves = new Food("Acacia Leaves", FoodType.PLANT, 20);
        Food watermelon = new Food("Watermelon", FoodType.PLANT, 15);

        Feeder rookieFeeder = new Feeder(1, "John", 1);
        Trainer proTrainer = new Trainer(2, "Trevor", 4);

        myZoo.addEmployee(rookieFeeder);
        myZoo.addEmployee(proTrainer);

        Lion simba = new Lion("Simba", 4, 190.5, 80, "Savannah Enclosure");
        Elephant dumbo = new Elephant("Dumbo", 10, 4000.0, 50, "Jungle Enclosure");
        Capybara donToliver = new Capybara("Don Toliver", 3, 50.0, 30, "VIP Pool");

        myZoo.addAnimal(simba);
        myZoo.addAnimal(dumbo);
        myZoo.addAnimal(donToliver);

        System.out.println("\n=== TEST 1: ANIMAL INFO ===");
        // Short info via employee
        rookieFeeder.tellAboutAnimal(simba);
        // Full info via overloaded method
        dumbo.getInfo(true);

        System.out.println("\n=== TEST 2: FEEDING ===");

        //Rookie tries to feed a Carnivore
        rookieFeeder.feedAnimal(simba, steak);

        //Feeder tries to give meat to a Herbivore
        rookieFeeder.feedAnimal(donToliver, steak);

        //Feeder gives correct food to a Herbivore
        rookieFeeder.feedAnimal(donToliver, watermelon);

        System.out.println("\n=== TEST 3: TRAINING ===");
        proTrainer.trainAnimal(simba);
        System.out.println();

        proTrainer.trainAnimal(dumbo);
        System.out.println();

        proTrainer.trainAnimal(donToliver);


        System.out.println("\n=== TEST 4: ZOO MANAGEMENT ===");
        // Upgrade the rookie feeder
        myZoo.changeEmployeeExperience(1, 2);

        //Level 2 Feeder feeding a Carnivore
        rookieFeeder.feedAnimal(simba, steak);

        //Feed Simba 3 steaks at once
        simba.feed(steak, 3);
    }
}