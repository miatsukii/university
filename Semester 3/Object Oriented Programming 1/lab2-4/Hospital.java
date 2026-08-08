import java.util.ArrayList;

public class Hospital {
    private String hosname;
    private String cat;
    private String add;
    private String sosph;
    private ArrayList<Department> deps;

    public Hospital(String hosname, String cat, String add, String sosph) {
        this.hosname = hosname;
        this.cat = cat;
        this.add = add;
        this.sosph = sosph;
        this.deps = new ArrayList<>();
    }
    public String getHosname() {
        return hosname;
    }
    public String getCat() {
        return cat;
    }
    public String getAdd() {
        return add;
    }
    public String getSosph() {
        return sosph;
    }
    public void setHosname(String hosname) {
        this.hosname = hosname;
    }
    public void setCat(String cat) {
        this.cat = cat;
    }
    public void setAdd(String add) {
        this.add = add;
    }
    public void setSosph(String sosph) {
        this.sosph = sosph;
    }
    public void addDepartment(Department dep) {
        deps.add(dep);
    }
    public void removeDepartment(Department dep) {
        deps.remove(dep);
    }
    @Override
    public String toString() {
        return "Hospital Name: " + hosname + ", Category: " + cat + ", Address: " + add + ", SOS Phone: " + sosph + ", Departments: " + deps;
    }
}