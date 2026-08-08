import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        SimCard sim1 = new SimCard(101, "123-456-7890");
        SimCard sim2 = new SimCard(102, "098-765-4321");
        SimCard sim3 = new SimCard(103, "555-555-5555");

        Mobile mobile1 = new Mobile("BrandA", "ModelX", 6.5f, "OS1", 48, 3.2, 8, "ProcModel1", 2.8, sim1);
        Mobile mobile2 = new Mobile("BrandB", "ModelY", 6.0f, "OS2", 64, 2.8, 6, "ProcModel2", 2.5, sim2);
        Mobile mobile3 = new Mobile("BrandC", "ModelZ", 5.8f, "OS3", 12, 3.0, 4, "ProcModel3", 2.2, sim3);

        mobile1.display();
        mobile2.display();
        mobile3.display();

        int comparisonResult = mobile1.compare(mobile2);
        if (comparisonResult < 0) {
            System.out.println(mobile2.getmodel() + " has a better camera resolution than " + mobile1.getmodel());
        } else if (comparisonResult > 0) {
            System.out.println(mobile1.getmodel() + " has a better camera resolution than " + mobile2.getmodel());
        } else {
            System.out.println("Both mobiles have the same camera resolution.");
        }

        ArrayList<Mobile> mobiles = new ArrayList<>();
        mobiles.add(mobile1);
        mobiles.add(mobile2);
        mobiles.add(mobile3);

        mobiles.sort((m1, m2) -> Double.compare(m1.performance(), m2.performance()));
    }
}