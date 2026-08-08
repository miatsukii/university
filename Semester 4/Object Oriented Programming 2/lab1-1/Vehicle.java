public class Vehicle {
    private String maker;
    private int topSpeed;
    private String fuelType;
    private String plaqueNumber;
    private String transmissiontype;
    private Engine engine;

    public Vehicle(String maker, int topSpeed, String fuelType, String plaqueNumber, String transmissiontype, int horsepower, float engineCapability) {
        this.maker = maker;
        this.topSpeed = topSpeed;
        this.fuelType = fuelType;
        this.plaqueNumber = plaqueNumber;
        this.transmissiontype = transmissiontype;
        this.engine = new Engine(horsepower, engineCapability);
    }

    public String getMaker() {
        return maker;
    }

    public void setMaker(String maker) {
        this.maker = maker;
    }

    public int getTopSpeed() {
        return topSpeed;
    }

    public void setTopSpeed(int topSpeed) {
        this.topSpeed = topSpeed;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public String getPlaqueNumber() {
        return plaqueNumber;
    }

    public void setPlaqueNumber(String plaqueNumber) {
        this.plaqueNumber = plaqueNumber;
    }

    public String getTransmissiontype() {
        return transmissiontype;
    }

    public void setTransmissiontype(String transmissiontype) {
        this.transmissiontype = transmissiontype;
    }

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public void displayInfo(){
        System.out.println("Vehicle [maker=" + maker + ", topSpeed=" + topSpeed + ", fuelType=" + fuelType + ", plaqueNumber="
                + plaqueNumber + ", transmissiontype=" + transmissiontype + ", engine=" + engine + "]");
    }
   
}
