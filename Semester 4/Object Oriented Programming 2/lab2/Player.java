public class Player {
    private String playerName;
    private String category;
    private String nationality;

    public Player(String playerName, String category, String nationality) {
        this.playerName = playerName;
        this.category = category;
        this.nationality = nationality;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getNationality() {
        return nationality;
    }
    
    public void setNationality(String nationality) {
        this.nationality = nationality;
    } 
}
