public class Engine {
    private int horsepower;
    private float engineCapability;
    
    public Engine(int horsepower, float engineCapability) {
        this.horsepower = horsepower;
        this.engineCapability = engineCapability;
    }

    public int getHorsepower() {
        return horsepower;
    }

    public void setHorsepower(int horsepower) {
        this.horsepower = horsepower;
    }

    public float getEngineCapability() {
        return engineCapability;
    }

    public void setEngineCapability(float engineCapability) {
        this.engineCapability = engineCapability;
    }

    public void displayinfo(){
        System.out.println("Engine [horsepower=" + horsepower + ", engineCapability=" + engineCapability + "]");
    }
   
}
