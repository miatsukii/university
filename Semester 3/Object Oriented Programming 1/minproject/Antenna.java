public class Antenna {
    private double x, y;
    private double coverage;
    private int capacity;
    private int active;

    public Antenna(double x, double y, double coverage, int capacity) {
        this.x = x;
        this.y = y;
        this.coverage = coverage;
        this.capacity = capacity;
        this.active = 0;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setLocation(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getCoverage() {
        return coverage;
    }

    public void setCoverage(double coverage) {
        this.coverage = coverage;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getActive() {
        return active;
    }

    public void setActive(int active) {
        this.active = active;
    }

    public boolean InCoverage(Phone phone) {
        double distance = Math.sqrt(Math.pow((this.x - phone.getX()), 2) + Math.pow((this.y - phone.getY()), 2));
        return distance <= coverage;
    }

    public void incrementActiveCalls() {
        if (active < capacity) {
            active++;
        } else {
            System.out.println("Antenna capacity reached.");
        }
    }

    public void decrementActiveCalls() {
        if (active > 0) {
            active--;
        } else {
            System.out.println("No active calls to decrement.");
        }
    }

    public boolean canAcceptNewCall(){
        return active < capacity;
    }
}
