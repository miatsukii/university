public class Ram {
    private int capacity ;
    private double frequency;

    public Ram( double frequency,int capacity){
        this.frequency=frequency;
        this.capacity=capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getFrequency() {
        return frequency;
    }

    public void setFrequency(double frequency) {
        this.frequency = frequency;
    } 
}