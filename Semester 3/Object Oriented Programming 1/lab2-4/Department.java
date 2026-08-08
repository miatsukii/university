import java.util.ArrayList;

public class Department {
    private String spe;
    private int iddep;
    private ArrayList<Doctor> ds;

    public Department(int iddep, String spe, ArrayList<Doctor> ds) {
        this.iddep = iddep;
        this.spe = spe;
        this.ds = ds;
    }
    public String getSpe() {
        return spe;
    }
    public int getIddep() {
        return iddep;
    }
    public void setSpe(String spe) {
        this.spe = spe;
    }
    public void setIddep(int iddep) {
        this.iddep = iddep;
    }
    public void addDoctor(Doctor d) {
        ds.add(d);
    }
    public void removeDoctor(Doctor d) {
        ds.remove(d);
    }
    @Override
    public String toString() {
        return "Department ID: " + iddep + ", Specialty: " + spe + ", Doctors: " + ds;
    }
}