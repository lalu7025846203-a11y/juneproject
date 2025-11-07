package contolstatmentwork;

import java.util.Scanner;

public class Program6 {

	public static void main(String[] args) {
	        Scanner scan = new Scanner(System.in);

	        System.out.print("Enter the first number: ");
	        int a = scan.nextInt();

	        System.out.print("Enter the second number: ");
	        int b = scan.nextInt();

	        System.out.print("Enter the third number: ");
	        int c = scan.nextInt();
	        int greatest;

	        if (a >= b && a >= c) {
	            greatest = a;
	        } else if (b >= a && b >= c) {
	            greatest = b;
	        } else {
	            greatest = c;
	        }
	        System.out.println("The greatest number is: " + greatest);
	    }
}