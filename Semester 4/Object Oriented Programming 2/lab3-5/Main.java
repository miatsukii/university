import java.io.FileOutputStream;
import java.io.IOException;

public class Main {
// testing the f.close() in try 

    public static void main(String[] args) {
        String filePath = "Students.txt"; 
        try (FileOutputStream fos = new FileOutputStream(filePath)) {
        Student s1 = new Student("Shahad", "setif", "CS");
        Student s2 = new Student("Amjed", "setif", "CS");
        Student s3 = new Student("Maiss", "setif", "CS");
        Student s4 = new Student("Siwar", "setif", "CS");
        Student s5 = new Student("Tesnim", "setif", "CS");

        s1.writeInFile(fos);
        s2.writeInFile(fos);
        s3.writeInFile(fos);
        s4.writeInFile(fos);
        s5.writeInFile(fos);
 
        System.out.println("Data successfully written !");
        } catch (IOException e) {
            System.out.println("Error writing file");
        }
    }

// testing the f.close() in finally

    // public static void main(String[] args) {
    //     FileOutputStream fos = null;
    //     try{
    //     Student s1 = new Student("Shahad", "setif", "CS");
    //     Student s2 = new Student("Amjed", "setif", "CS");
    //     Student s3 = new Student("Maiss", "setif", "CS");
    //     Student s4 = new Student("Siwar", "setif", "CS");
    //     Student s5 = new Student("Tesnim", "setif", "CS");
        
    //     String filePath = "Students.txt"; 
    //     fos = new FileOutputStream(filePath);

    //     s1.writeInFile(fos);
    //     s2.writeInFile(fos);
    //     s3.writeInFile(fos);
    //     s4.writeInFile(fos);
    //     s5.writeInFile(fos);

 
    //     System.out.println("Data successfully written !");
    //     } catch (IOException e) {
    //         System.out.println("Error writing file");
    //     } finally {
    //         try {
    //             if (fos != null) {
    //                 fos.close();
    //             }
    //         } catch (IOException e) {
    //             System.out.println("Error closing file");
    //         }
    //     }
    // }

// closing inside the try block (not recommended)

    // public static void main(String[] args) { 
    //     try {
    //     Student s1 = new Student("Shahad", "setif", "CS");
    //     Student s2 = new Student("Amjed", "setif", "CS");
    //     Student s3 = new Student("Maiss", "setif", "CS");
    //     Student s4 = new Student("Siwar", "setif", "CS");
    //     Student s5 = new Student("Tesnim", "setif", "CS");

    //     String filePath = "Students.txt"; 
    //     FileOutputStream fos = new FileOutputStream(filePath);

    //     s1.writeInFile(fos);
    //     s2.writeInFile(fos);
    //     s3.writeInFile(fos);
    //     s4.writeInFile(fos);
    //     s5.writeInFile(fos);

    //     fos.close(); 
    //     System.out.println("Data successfully written !");
    //     } catch (IOException e) {
    //         System.out.println("Error writing file");
    //     }
    // }
}
