public class Main {

    public static void main(String[] args) {
        Car car1 = new Car("Toyota", "Corolla", "Red", 180, true, 1.8, "Gasoline", 60, 50000);
        Car car2 = new Car("Honda", "Civic", "Blue", 200, false, 2.0, "Gasoline", 80, 30000);

        System.out.println("Before Acceleration:");
        car1.DisplayCarDetails();
        car2.DisplayCarDetails();

        car1.accelerate(20); 
        car2.accelerate(15); 

        System.out.println("\nAfter Acceleration:");
        car1.DisplayCarDetails();
        car2.DisplayCarDetails();

        Car fasterCar = Car.car_compareSpeed(car1, car2);
        System.out.println("\nFaster Car:");
        fasterCar.DisplayCarDetails();
    }
}