public class RaceCar extends Car{
    private String typeOfRace;

    public RaceCar(String maker, int topSpeed, String fuelType, String plaqueNumber, String transmissiontype, int horsepower, float engineCapability, int numberOfDoors, boolean hasParkingSensors, String typeOfRace) {
        super(maker, topSpeed, fuelType, plaqueNumber, transmissiontype, horsepower, engineCapability, numberOfDoors,hasParkingSensors);
        this.typeOfRace = typeOfRace;
    }

    public String getTypeOfRace() {
        return typeOfRace;
    }

    public void setTypeOfRace(String typeOfRace) {
        this.typeOfRace = typeOfRace;
    }

}
