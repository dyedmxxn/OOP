abstract public class Vehicle implements Driveable {
    private String brand;
    private String model;
    private int maxSpeed;
    private int capacity;
    private int currentSpeed;

    public Vehicle(String brand, String model, int maxSpeed, int capacity) {
        this.brand = brand;
        this.model = model;
        this.maxSpeed = maxSpeed;
        this.capacity = capacity;
        this.currentSpeed = 0;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getCurrentSpeed() {
        return currentSpeed;
    }

    public void setCurrentSpeed(int currentSpeed) {
        if (currentSpeed >= 0 && currentSpeed <= maxSpeed) {
            this.currentSpeed = currentSpeed;
        } else {
            System.out.println("Invalid speed setting.");
        }
    }

    public abstract void displayInfo();

    public void displayCurrentSpeed() {
        System.out.printf("Current speed of %s %s is %d km/h\n", brand, model, currentSpeed);
    }

    public void displayCapacity() {
        System.out.printf("%s %s capacity is %d\n", brand, model, capacity);
    }
}
