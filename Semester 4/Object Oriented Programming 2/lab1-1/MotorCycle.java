public class MotorCycle extends Vehicle {
    private float seatHeight;
    private boolean hasTractionControl;

    public MotorCycle(String maker, int topSpeed, String fuelType, String plaqueNumber, String transmissiontype, int horsepower, float engineCapability, float seatHeight, boolean hasTractionControl) {
        super(maker, topSpeed, fuelType, plaqueNumber, transmissiontype, horsepower, engineCapability);
        this.seatHeight = seatHeight;
        this.hasTractionControl = hasTractionControl;
    }

    public float getSeatHeight() {
        return seatHeight;
    }

    public void setSeatHeight(float seatHeight) {
        this.seatHeight = seatHeight;
    }

    public boolean isHasTractionControl() {
        return hasTractionControl;
    }

    public void setHasTractionControl(boolean hasTractionControl) {
        this.hasTractionControl = hasTractionControl;
    }

    public void displayInfo(){
        System.out.println("MotorCycle [seatHeight=" + seatHeight + ", hasTractionControl=" + hasTractionControl + ", Maker="
                + getMaker() + ", TopSpeed=" + getTopSpeed() + ", FuelType=" + getFuelType()
                + ", PlaqueNumber=" + getPlaqueNumber() + ", Transmissiontype=" + getTransmissiontype() + "]");
    }

}
