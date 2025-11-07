package work;
import java.util.Scanner;

public class SwapTwoValue {
	
	public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter first number a: ");
        int a = scan.nextInt();

        System.out.print("Enter second number b: ");
        int b = scan.nextInt();

        // Swap using a temporary variable
        int temp = a;
        a = b;
        b = temp;

        System.out.println("After swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        scan.close(); 
    }
}

