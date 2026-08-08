import java.util.ArrayList;

public abstract class IndividualGame extends Game{
    private int nbRounds;
    private int timePerRound;
    
    public IndividualGame(String gameName, ArrayList<Player> player, int nbRounds, int timePerRound) {
        super(gameName, player);
        this.nbRounds = nbRounds;
        this.timePerRound = timePerRound;
    }

    public int getNbRounds() {
        return nbRounds;
    }

    public void setNbRounds(int nbRounds) {
        this.nbRounds = nbRounds;
    }

    public int getTimePerRound() {
        return timePerRound;
    }

    public void setTimePerRound(int timePerRound) {
        this.timePerRound = timePerRound;
    }

    public abstract boolean KoTermination();
}
