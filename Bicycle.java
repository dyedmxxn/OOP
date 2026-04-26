class Bicycle extends Vehicle {
    public Bicycle(String brand, String model, int maxSpeed, int capacity) {
        super(brand, model, maxSpeed, capacity);
    }

    @Override
    public void start() {
        System.out.println("Pedaling the bicycle");
        setCurrentSpeed(15);
    }

    @Override
    public void stop() {
        System.out.println("Using bicycle brakes");
        setCurrentSpeed(0);
    }

    @Override
    public void displayInfo() {
        System.out.printf("Bicycle (i): %s %s\n", getBrand(), getModel());
    }
}
