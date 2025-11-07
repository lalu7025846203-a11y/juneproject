package work;
import java.util.Scanner;

public class Evenornot {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scan.nextInt();

        String result = (number % 2 == 0) ? "Even" : "Not Even";

        System.out.println("The number " + number + " is " + result);

        scan.close(); 
    }
}