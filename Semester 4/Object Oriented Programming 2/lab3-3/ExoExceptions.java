import java.util.InputMismatchException;
import java.util.Scanner;

public class ExoExceptions {
    
// Approach with a single try-catch block for all exceptions

    public static void main(String[] args) {
        try {    
        String nb="123";     
        System.out.println("Root Square of nb ="+Calculator.rootSquare(Calculator.convertToDble((nb)))); 
         
        System.out.print("Enter an Integer Number : "); 
        Scanner s=new Scanner(System.in);     
        int n=s.nextInt();       
     
        double d=Calculator.divide(Integer.parseInt(nb), n);     
        System.out.println("nb / n  ="+d);      
        System.out.println("Root Square of 1/(nb/n)  ="+Calculator.rootSquare(1/d));    
        int []t=new int [Calculator.divide(n,Calculator.convertToInt(nb))]; 
        int i=0;     
        for (i=0; i<t.length;i++) 
        t[i]=(int)Calculator.power(n, i);     
        System.out.println(t[3]);
        } catch (InputMismatchException e) {
            System.out.println("Error : Please enter an Integer Number.");
        } catch (ArithmeticException e) {
            System.out.println("Error : Division by zero is not allowed.");
        } catch (NegativeArraySizeException e) {
            System.out.println("Error : Negative array size is not allowed.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error : Array index out of bounds.");
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

// Alternative approach with multiple try-catch blocks for more specific error handling

    // public static void main(String[] args) {   
    //     String nb="123";     
    //     System.out.println("Root Square of nb ="+Calculator.rootSquare(Calculator.convertToDble((nb)))); 
    //     int n = 0;
    //     double d = 0.0;
    //     int[] t = null;
    //     System.out.print("Enter an Integer Number : "); 
    //     Scanner s=new Scanner(System.in);
    //     try {
    //     n=s.nextInt();
    //     } catch (InputMismatchException e) {
    //         System.out.println("Error : Please enter an Integer Number.");
    //         return;
    //     }       
    //     try {
    //     d=Calculator.divide(Integer.parseInt(nb), n);     
    //     System.out.println("nb / n  ="+d);
    //     } catch (ArithmeticException e) {
    //         System.out.println("Error : Division by zero is not allowed.");
    //     }
    //     try{
    //     System.out.println("Root Square of 1/(nb/n)  ="+Calculator.rootSquare(1/d));
    //     } catch (ArithmeticException e) {
    //         System.out.println("Error : Division by zero is not allowed.");
    //     }
    //     try {
    //     t=new int [Calculator.divide(n,Calculator.convertToInt(nb))];
    //     } catch (NegativeArraySizeException e) {
    //         System.out.println("Error : Negative array size is not allowed.");
    //     } 
    //     int i=0;     
    //     for (i=0; i<t.length;i++) 
    //     t[i]=(int)Calculator.power(n, i);
    //     try{     
    //     System.out.println(t[3]);
    //     } catch (ArrayIndexOutOfBoundsException e) {
    //         System.out.println("Error : Array index out of bounds.");
    //     }
    // }
}
