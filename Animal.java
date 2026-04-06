public abstract class Animal {
    private String name;
    private DietType dietType;
    private int age;
    private double weight;
    private int hungerLevel;
    private String location;

    public Animal(String name, DietType dietType, int age, double weight, int hungerLevel, String location) {
        this.name = name;
        this.dietType = dietType;
        this.age = age;
        this.weight = weight;
        this.hungerLevel = hungerLevel;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public DietType getDietType() {
        return dietType;
    }

    public void setDietType(DietType dietType) {
        this.dietType = dietType;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getHungerLevel() {
        return hungerLevel;
    }

    public void setHungerLevel(int hungerLevel) {
        this.hungerLevel = hungerLevel;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public abstract void makeSound();
    public abstract void move();

    public void feed(Food food) {
        this.feed(food, 1);
    }
    public void feed(Food food, int amount) {
        boolean canEat = false;

        if (this.dietType == DietType.CARNIVORE && food.getType() == FoodType.MEAT) {
            canEat = true;
        }
        else if (this.dietType == DietType.HERBIVORE && food.getType() == FoodType.PLANT) {
            canEat = true;
        }

        if (canEat) {
            int totalSatiety = food.getSatiety() * amount;
            this.hungerLevel -= totalSatiety;

            // Prevent negative hunger
            if (this.hungerLevel < 0) {
                this.hungerLevel = 0;
            }

            System.out.printf("%s ate %d portion(s) of %s. Current hunger: %d\n", this.name, amount, food.getName(), this.hungerLevel);
        }
        else {
            System.out.printf("%s refuses to eat %s! It does not match %s's diet.\n", this.name, food.getName(), this.dietType);
        }
    }

    public void getInfo() {
        System.out.printf("Animal: %s | Diet: %s\n", this.name, this.dietType);
    }
    public void getInfo(boolean fullInfo) {
        if (fullInfo) {
            System.out.printf("Name: %s | Diet: %s | Age: %d | Weight: %.2f | Hunger: %d | Location: %s\n", this.name, this.dietType, this.age, this.weight, this.hungerLevel, this.location);
        }
        else {
            this.getInfo();
        }
    }
}
