import java.util.ArrayList;

public abstract class CollectiveGame extends Game{
    private int timeOfGame;
    private int teamSize;

    public CollectiveGame(String gameName, ArrayList<Player> player, int timeOfGame, int teamSize) {
        super(gameName, player);
        this.timeOfGame = timeOfGame;
        this.teamSize = teamSize;
    }

    public int getTimeOfGame() {
        return timeOfGame;
    }

    public void setTimeOfGame(int timeOfGame) {
        this.timeOfGame = timeOfGame;
    }

    public int getTeamSize() {
        return teamSize;
    }

    public void setTeamSize(int teamSize) {
        this.teamSize = teamSize;
    }

    public abstract boolean haveGoal();
}
