import java.util.ArrayList;

public class Memory {
    private int capmg;
    private ArrayList<Process> processes;

    public Memory(int capmg) {
        this.capmg = capmg;
        this.processes = new ArrayList<>();
    }

    public void loadProcess(Process p){
        if (p.isLoad()){
            System.out.println(p.getId() + " is already loaded.");
        }
        if (p.getCapacity() <= capmg){
            processes.add(p);
            p.setLoad(true);
            capmg -= p.getCapacity();
            System.out.println(p.getId() + " loaded successfully.");
        } else {
            System.out.println("Not enough memory to load " + p.getId());
        }
    }

    public void freeProcess(Process p){
        if (p.isLoad()){
            processes.remove(p);
            p.setLoad(false);
            capmg += p.getCapacity();
            System.out.println(p.getId() + " freed successfully.");
        } else {
            System.out.println(p.getId() + " is not loaded.");
        }
    }
}
