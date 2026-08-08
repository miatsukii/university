public class Test {
    public static void main(String[] args) {
        Person p1=new Person ("Ahmed","Alger",2000);
        Employee emp1=new Employee("Mohammed","Oran",1985, "Mécanicien", 75000, 25000);
        Person  p2=new Employee("Ali","Setif",1990, "Informaticien", 65000, 15000);
        Student e1=new Student("Djamel","Setif",2005,"Informatique","L2");
        Person e2=new Student("Lamia","Constantine",2002,"Chimie","M2");

        p1=e1 ; p1.displayInfo () ; System.out.println("Age = "+e1.calculateAge(2023) ); 
        p2=emp1 ;p2.displayInfo () ; System.out.println("Salaire = "+emp1.calculateSalary() ); 
        Person [] tp={p1,p2,emp1 ,e1,e2} ;  
        for (Person p : tp) 
            p.displayInfo() ;
    }
}
