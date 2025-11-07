package work;
import java.util.Scanner;

public class SumOfTwoInteger {
	

	 public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Input the first number: ");
        int p = scan.nextInt();

        System.out.print("Input the second number: ");
        int q = scan.nextInt();

        System.out.print("Input the third number: ");
        int r = scan.nextInt();

        boolean result = ((p + q) == r || (q + r) == p || (r + p) == q);
        System.out.println("The result is: " + result);

        scan.close(); 
    }
}



