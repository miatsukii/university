import java.util.ArrayList;

public class Phone {
    private int battery;
    private SimCard simCard;
    private double x, y;
    private boolean inCall;
    private Antenna connectedAntenna;

    public Phone(int battery, String number, double x, double y) {
        this.battery = battery;
        this.simCard = new SimCard(number);
        simCard.setActive(true);
        this.x = x;
        this.y = y;
        this.inCall = false;
    }

    public int getBattery() {
        return battery;
    }

    public void setBattery(int battery) {
        this.battery = battery;
    }

    public SimCard getSimCard() {
        return simCard;
    }

    public void setSimCard(SimCard simCard) {
        this.simCard = simCard;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setLocation(double x, double y, Network network) {
        this.x = x;
        this.y = y;

        if(inCall && !connectedAntenna.InCoverage(this)) {
            System.out.println("Moved out of coverage during call. Ending call.");
            endCall(network);
        }
    }

    public boolean canMakeCall(double callCost, Network network) {
        return battery > 0 && simCard.isActive() && simCard.sufficient(callCost) && !inCall;
    }

    public boolean canReceiveCall(Network network) {
        return battery > 0 && !inCall && network.nearestAntenna(this) != null;
    }
    
    public void makeCall(double callCost, Network network) {
        Antenna antenna = network.nearestAntenna(this);
        if (!canMakeCall(callCost, network) || antenna == null) {
            System.out.println("Cannot make the call.");
        } else if (antenna != null && antenna.canAcceptNewCall()) {
            simCard.deduct(callCost);
            battery -= 1;
            inCall = true;
            antenna.incrementActiveCalls();
            connectedAntenna = antenna;
            System.out.println("Call connected.");
        }
    }

    public void endCall(Network network) {
        if (inCall) {
            connectedAntenna.decrementActiveCalls();
            inCall = false;
            connectedAntenna = null;
            System.out.println("Call ended.");
        }
    }

    public static void main(String[] args) {

        Antenna a = new Antenna(0, 0, 10, 5);
        Antenna b = new Antenna(5, 5, 10, 5);
        Antenna c = new Antenna(30, 30, 1, 5);

        ArrayList<Antenna> antennaList = new ArrayList<>();
        antennaList.add(a);
        antennaList.add(b);
        antennaList.add(c);

        Network network = new Network(antennaList);

        Antenna a1 = new Antenna(0, 0, 10, 1);
        Antenna a2 = new Antenna(15, 0, 10, 2);

        network.addAntenna(a1);
        network.addAntenna(a2);

        Phone phone1 = new Phone(50, "0550123456", 2, 2);

        System.out.println("---- Making Call ----");
        phone1.makeCall(5, network);

        System.out.println("---- Moving inside coverage ----");
        phone1.setLocation(3, 3, network);

        System.out.println("---- Moving outside coverage ----");
        phone1.setLocation(50, 50, network);

        System.out.println("---- Try calling outside coverage ----");
        phone1.makeCall(5, network);
    }
}
