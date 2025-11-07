package contolstatmentwork;

import java.util.Scanner;



public class Program5 {

	public static void main(String[] args) {

		        Scanner scan = new Scanner(System.in);

		        System.out.print("Enter a number: ");
		        int number = scan.nextInt();

		        if (number % 2 == 0) {
		            System.out.println(1);  
		        } else {
		            System.out.println(0);  
		        }
	}
}