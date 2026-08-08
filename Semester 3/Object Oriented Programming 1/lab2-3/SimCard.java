public class SimCard {
    private int Sim_id;
    private String number;

    public SimCard(int Sim_id,String number){
        this.Sim_id=Sim_id;
        this.number=number;
    }

    public int getSim_id() {
        return Sim_id;
    }

    public void setSim_id(int sim_id) {
        this.Sim_id = sim_id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}
