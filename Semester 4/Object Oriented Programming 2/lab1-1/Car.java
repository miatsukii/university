public class Car extends Vehicle{
    private int numberOfDoors;
    private boolean hasParkingSensors;

    public Car(String maker, int topSpeed, String fuelType, String plaqueNumber, String transmissiontype, int horsepower, float engineCapability, int numberOfDoors, boolean hasParkingSensors) {
        super(maker, topSpeed, fuelType, plaqueNumber, transmissiontype, horsepower, engineCapability);
        this.numberOfDoors = numberOfDoors;
        this.hasParkingSensors = hasParkingSensors;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;
    }

    public boolean isHasParkingSensors() {
        return hasParkingSensors;
    }

    public void setHasParkingSensors(boolean hasParkingSensors) {
        this.hasParkingSensors = hasParkingSensors;
    }

    public void displayInfo(){
        System.out.println("Car [numberOfDoors=" + numberOfDoors + ", hasParkingSensors=" + hasParkingSensors + ", Maker="
                + getMaker() + ", TopSpeed=" + getTopSpeed() + ", FuelType=" + getFuelType()
                + ", PlaqueNumber=" + getPlaqueNumber() + ", Transmissiontype=" + getTransmissiontype() + "]");
    }

}
