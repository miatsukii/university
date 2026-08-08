import java.util.ArrayList;

public class Karate extends IndividualGame implements Combat{

    public Karate(String gameName, ArrayList<Player> player, int nbRounds, int timePerRound) {
        super(gameName, player, nbRounds, timePerRound);
    }

    public boolean KoTermination() {
        return false;
    }

    public void result() {
        
    }

    public void winnerPrize() {
        
    }

    public void OutOfRingPinalty() {
        
    }  
}
