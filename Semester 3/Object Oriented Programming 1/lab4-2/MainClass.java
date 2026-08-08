import java.util.ArrayList;

public class MainClass {
    public static void main(String[] args) {
        Memory memory = new Memory(1000);

        ArrayList<Process> processList = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            String id = KeyboardRead.readString("Enter process ID:");
            int capacity = KeyboardRead.readInt("Enter process capacity:");
            Process p = new Process(id, capacity, false);
            processList.add(p);
        }

        memory.loadProcess(processList.get(0));
        memory.loadProcess(processList.get(1));
        memory.freeProcess(processList.get(0));
        memory.loadProcess(processList.get(2));
        memory.loadProcess(processList.get(3));
        memory.loadProcess(processList.get(4));
        memory.freeProcess(processList.get(4));
    }
}