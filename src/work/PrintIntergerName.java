package work;
import java.util.Scanner;

public class PrintIntergerName {
	
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in); 

        System.out.print("Enter the integer: ");
        int number = scan.nextInt(); 

        System.out.println("Entered Integer is: " + number);

        scan.close(); 
    }
}


