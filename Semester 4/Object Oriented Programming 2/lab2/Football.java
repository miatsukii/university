import java.util.ArrayList;

public class Football extends CollectiveGame implements BallBased, FeetBased{

    public Football(String gameName, ArrayList<Player> player, int timeOfGame, int teamSize) {
        super(gameName, player, timeOfGame, teamSize);
    }

    public boolean haveGoal() {
        return false;
    }

    public void result() {
        
    }

    public void winnerPrize() {
        
    }

    public void displayBallSize() {
    
    }

    public void penaltyHandTouch() {
        
    }
}
