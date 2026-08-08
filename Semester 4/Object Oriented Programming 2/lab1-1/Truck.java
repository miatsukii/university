public class Truck extends Vehicle{
    private float dumpTruckCapacity;
    private boolean trailerSupport;
    
    public Truck(String maker, int topSpeed, String fuelType, String plaqueNumber, String transmissiontype, int horsepower, float engineCapability, float dumpTruckCapacity, boolean trailerSupport) {
        super(maker, topSpeed, fuelType, plaqueNumber, transmissiontype, horsepower, engineCapability);
        this.dumpTruckCapacity = dumpTruckCapacity;
        this.trailerSupport = trailerSupport;
    }

    public float getDumpTruckCapacity() {
        return dumpTruckCapacity;
    }

    public void setDumpTruckCapacity(float dumpTruckCapacity) {
        this.dumpTruckCapacity = dumpTruckCapacity;
    }

    public boolean isTrailerSupport() {
        return trailerSupport;
    }

    public void setTrailerSupport(boolean trailerSupport) {
        this.trailerSupport = trailerSupport;
    }

    public void displayInfo(){
        System.out.println("Truck [dumpTruckCapacity=" + dumpTruckCapacity + ", trailerSupport=" + trailerSupport + ", Maker="
                + getMaker() + ", TopSpeed=" + getTopSpeed() + ", FuelType=" + getFuelType()
                + ", PlaqueNumber=" + getPlaqueNumber() + ", Transmissiontype=" + getTransmissiontype() + "]");
    }
    
}
