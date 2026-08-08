import java.util.ArrayList;

public class BasketBall extends CollectiveGame implements BallBased , HandsBased{

    public BasketBall(String gameName, ArrayList<Player> player, int timeOfGame, int teamSize) {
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

    public void penaltyFeetTouch() {
        
    } 
}
