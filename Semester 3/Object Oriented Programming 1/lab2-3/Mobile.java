public class Mobile {
    private Ram ram;
    private Processor processor;
    private SimCard simCard;
    private String brand;
    private String model;
    private float screenSize;
    private String os;
    private int camReso;

    public Mobile(String brand, String model, float screenSize, String os, int camReso, double frequency, int capacity, String modle, double frequancy, SimCard simCard) {
        this.brand = brand;
        this.model = model;
        this.screenSize = screenSize;
        this.os = os;
        this.camReso = camReso;
        this.ram = new Ram(frequency, capacity);
        this.processor = new Processor(modle, frequancy);
        this.simCard = simCard;
    }

    public String getmodel(){
        return model;
    }

    public double performance(){
        return ram.getCapacity() * processor.getFrequancy();
    }

    public int compare(Mobile other){
        return Integer.compare(this.camReso, other.camReso);
    }
    
    public void display(){
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Screen Size: " + screenSize + " inches");
        System.out.println("Operating System: " + os);
        System.out.println("Camera Resolution: " + camReso + " MP");
        System.out.println("RAM Capacity: " + ram.getCapacity() + " GB");
        System.out.println("RAM Frequency: " + ram.getFrequency() + " GHz");
        System.out.println("Processor Model: " + processor.getModel());
        System.out.println("Processor Frequency: " + processor.getFrequancy() + " GHz");
        System.out.println("Performance Score: " + performance());
        System.out.println("SIM Card ID: " + simCard.getSim_id());
        System.out.println("SIM Card Number: " + simCard.getNumber());
        System.out.println();
    }
}