import java.util.ArrayList;

public class Chess extends IndividualGame{

    public Chess(String gameName, ArrayList<Player> player, int nbRounds, int timePerRound) {
        super(gameName, player, nbRounds, timePerRound);
    }

    public boolean KoTermination() {
        return false;
    }
 
    public void result() {
        
    }

    public void winnerPrize() {
        
    }  
}
