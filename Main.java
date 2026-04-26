import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Car car1 = new Car("Toyota", "Camry", 220, 5, 20);
        Motorcycle moto1 = new Motorcycle("Yamaha", "R1", 180, 2, 15);
        Bicycle bike1 = new Bicycle("Trek", "Marlin", 30, 1);

        ArrayList<Vehicle> vehicles = new ArrayList<>(List.of(car1, moto1, bike1));

        for(int i = 0; i < vehicles.size(); i++) {
            testVehicles(vehicles.get(i));
        }
    }

    public static void testVehicles(Vehicle v) {
        System.out.println("=====================================");
        v.displayInfo();
        v.displayCapacity();

        if (v instanceof Motorized) {
            Motorized motorVehicle = (Motorized) v;
            motorVehicle.startEngine();
            motorVehicle.displayMaxDistance();
            motorVehicle.refuel(5);
        }

        v.start();
        v.displayCurrentSpeed();
        v.stop();
        v.displayCurrentSpeed();
        System.out.println("=====================================\n");
    }
}