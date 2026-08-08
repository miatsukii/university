public class Employee extends Person {
    private String position;
    private int baseSalary;
    private int bonus;
    
    public Employee(String name, String address, int birthDate, String position, int baseSalary, int bonus) {
        super(name, address, birthDate);
        this.position = position;
        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public int getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(int baseSalary) {
        this.baseSalary = baseSalary;
    }

    public int getBonus() {
        return bonus;
    }

    public void setBonus(int bonus) {
        this.bonus = bonus;
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Employee [position=" + position + ", baseSalary=" + baseSalary + ", bonus=" + bonus + "]");
    }

    public double calculateSalary(){
        return baseSalary + bonus - (baseSalary * 0.09);
    }


}
