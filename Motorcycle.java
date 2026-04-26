class Motorcycle extends Vehicle implements Motorized {
    private int fuelLevel;
    private boolean isEngineStarted;

    public Motorcycle(String brand, String model, int maxSpeed, int capacity, int fuelLevel) {
        super(brand, model, maxSpeed, capacity);
        this.fuelLevel = fuelLevel;
        this.isEngineStarted = false;
    }

    @Override
    public void startEngine() {
        this.isEngineStarted = true;
        System.out.printf("%s %s started its engine\n", getBrand(), getModel());
    }

    @Override
    public void start() {
        if (!isEngineStarted) {
            System.out.println("Cannot start moving, the engine is off.");
            return;
        }
        System.out.printf("%s %s is driving\n", getBrand(), getModel());
        setCurrentSpeed(60);
    }

    @Override
    public void stop() {
        System.out.printf("%s %s is braking\n", getBrand(), getModel());
        setCurrentSpeed(0);
    }

    @Override
    public void refuel(int amount) {
        this.fuelLevel += amount;
        System.out.printf("Motorcycle refueled. Current fuel level: %dL\n", this.fuelLevel);
    }

    @Override
    public void displayMaxDistance() {
        int distance = fuelLevel * 10;
        System.out.printf("Max distance a motorcycle can drive: %d km\n", distance);
    }

    @Override
    public void displayInfo() {
        System.out.printf("Motorcycle: %s %s | Max Speed: %d km/h\n", getBrand(), getModel(), getMaxSpeed());
    }
}
