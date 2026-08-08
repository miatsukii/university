import java.util.Scanner;

public class KeyboardRead {
    private static Scanner scanner = new Scanner(System.in);
    public static String readString(String messege){
        System.out.println(messege);
        return scanner.nextLine();
    }

    public static int readInt(String messege){
        System.out.println(messege);
        int value = scanner.nextInt();
        scanner.nextLine(); 
        return value;
    }
}
