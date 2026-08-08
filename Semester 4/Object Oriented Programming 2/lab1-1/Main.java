import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        
        Vehicle vehicle = new Vehicle("Toyota", 1500, "Corolla", "VIN12345", "REG6789", 2018, 450);
        Car car = new Car("Honda", 1600, "Civic", "VIN54321", "REG9876", 2020, 480, 4, true);
        Truck truck = new Truck("Ford", 5000, "F-150", "VIN11223", "REG4455", 2022, 1200, 70.5f, true);
        MotorCycle motorcycle = new MotorCycle("Kawasaki", 220, "Ninja ZX-6R", "VIN99887", "REG2233", 2021, 200, 16.2f, true);
        RaceCar racecar = new RaceCar("Ferrari", 1350, "SF90", "VIN55667", "REG8899", 2023, 600, 4, true, "Formula 1");
        
        ArrayList<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(vehicle);
        vehicles.add(car);
        vehicles.add(truck);
        vehicles.add(motorcycle);
        vehicles.add(racecar);

        for (Vehicle v : vehicles) {
            v.displayInfo();
            System.out.println("\n");
        }

    }
}
