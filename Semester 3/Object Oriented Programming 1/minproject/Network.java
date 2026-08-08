import java.util.ArrayList;

public class Network {
    private ArrayList<Antenna> antennas;

    public Network(ArrayList<Antenna> ant) {
        this.antennas = ant;
    }

    public ArrayList<Antenna> getAntennas() {
        return antennas;
    }

    public void setAntennas(ArrayList<Antenna> antennas) {
        this.antennas = antennas;
    }

    public void addAntenna(Antenna antenna) {
        if (antennas.isEmpty()) {
            antennas.add(antenna);
            return;
        }
        for (Antenna a : antennas) {
            double distance = Math.sqrt(Math.pow((a.getX() - antenna.getX()), 2) + Math.pow((a.getY() - antenna.getY()), 2));
            if (distance < (a.getCoverage() + antenna.getCoverage())) {
                antennas.add(antenna);
                return;
            }
        }
        System.out.println("Antenna cannot be added due to coverage overlap.");
    }

    public Antenna nearestAntenna(Phone phone) {
        Antenna nearest = null;
        double minDistance = Double.MAX_VALUE;

        for (Antenna a : antennas) {
            if (a.InCoverage(phone) && a.canAcceptNewCall()){
                double distance = Math.sqrt(Math.pow((a.getX() - phone.getX()), 2) + Math.pow((a.getY() - phone.getY()), 2));
                if (distance < minDistance) {
                minDistance = distance;
                nearest = a;
                }
            }
        }
        return nearest;
    }
}
