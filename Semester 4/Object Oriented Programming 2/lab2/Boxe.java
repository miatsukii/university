import java.util.ArrayList;

public class Boxe extends IndividualGame implements HandsBased, Combat{

    public Boxe(String gameName, ArrayList<Player> player, int nbRounds, int timePerRound) {
        super(gameName, player, nbRounds, timePerRound);
    }

    public boolean KoTermination() {
        return false;
    }

    public void result() {
        
    }

    public void winnerPrize() {
        
    }

    public void penaltyFeetTouch() {
        
    }

    public void OutOfRingPinalty() {
        
    }      
}
