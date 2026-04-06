public class Food {
    private String name;
    private FoodType type;
    private int satiety;

    public Food(String name, FoodType type, int satiety) {
        this.name = name;
        this.type = type;
        this.satiety = satiety;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public FoodType getType() {
        return type;
    }

    public void setType(FoodType type) {
        this.type = type;
    }

    public int getSatiety() {
        return satiety;
    }

    public void setSatiety(int satiety) {
        if (satiety > 0) {
            this.satiety = satiety;
        } else {
            System.out.println("Food satiety must be greater than zero!");
        }
    }
}
