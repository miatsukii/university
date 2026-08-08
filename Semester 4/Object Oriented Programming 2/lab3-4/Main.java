import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Main {
// with finally block

    public static void main(String[] args) {
        System.out.println("Start Reading the content from the File : "); 
        readFile("myfile.txt"); 
        System.out.println("End of reading"); 
        System.out.println("End of the program ");} 
    static void readFile(String src) {
        FileInputStream f = null; 
        try {   
        f=new FileInputStream(src); 
        int r=0; 
        while ((r=f.read())!=-1) {System.out.print((char)r);}
        System.out.println();
        } catch (FileNotFoundException e) {
            System.out.println("Error : file not found");
        } catch (IOException e) {
            System.out.println("Error : Problem reading file");
        } finally {
            if (f != null) {
                try {
                    f.close();
                    System.out.println("File closed successfully.");
                } catch (IOException e) {
                    System.out.println("Error : Problem closing file");
                }
            }
        }
    }

// without finally block

    // public static void main(String[] args) { 
    //     System.out.println("Start Reading the content from the File : "); 
    //     readFile("myfile.txt"); 
    //     System.out.println("End of reading"); 
    //     System.out.println("End of the program ");} 
    // static void readFile(String src) { 
    //     try {   
    //     FileInputStream f=new FileInputStream(src); 
    //     int r=0; 
    //     while ((r=f.read())!=-1) {System.out.print((char)r);} 
    //     f.close();
    //     System.out.println();
    //     } catch (FileNotFoundException e) {
    //         System.out.println("Error : file not found");
    //     } catch (IOException e) {
    //         System.out.println("Error : Problem reading file");
    //     }
    // } 
}
