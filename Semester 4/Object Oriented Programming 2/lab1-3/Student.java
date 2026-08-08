public class Student extends Person {
    private String specialty;
    private String level;
    
    public Student(String name, String address, int birthDate, String specialty, String level) {
        super(name, address, birthDate);
        this.specialty = specialty;
        this.level = level;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Student [specialty=" + specialty + ", level=" + level + "]");
    } 
    
    public int calculateAge(int currentYear){
        return currentYear - getBirthDate();
    }
}
