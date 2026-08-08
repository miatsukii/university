import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Create Doctors
        Doctor doc1 = new Doctor(1234567890, "Dr. Smith", "Cardiology");
        Doctor doc2 = new Doctor(987654321, "Dr. Jones", "Neurology");

        // Create Departments and add Doctors
        ArrayList<Doctor> cardiologyDoctors = new ArrayList<>();
        cardiologyDoctors.add(doc1);
        Department cardiology = new Department(1, "Cardiology", cardiologyDoctors);

        ArrayList<Doctor> neurologyDoctors = new ArrayList<>();
        neurologyDoctors.add(doc2);
        Department neurology = new Department(2, "Neurology", neurologyDoctors);

        // Create Hospital and add Departments
        Hospital hospital = new Hospital("City Hospital", "General", "123 Main St", "555-1234");
        hospital.addDepartment(cardiology);
        hospital.addDepartment(neurology);

        // Print Hospital details
        System.out.println(hospital);
    }   
}