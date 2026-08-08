public class Processor {
    private String model;
    private double frequancy;
    
    public Processor(String model, double frequancy) {
        this.model = model;
        this.frequancy = frequancy;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getFrequancy() {
        return frequancy;
    }

    public void setFrequancy(double frequancy) {
        this.frequancy = frequancy;
    } 
}