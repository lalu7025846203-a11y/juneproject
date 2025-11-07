package contolstatmentwork;

import java.util.Scanner;

public class Work1 {
			    public static void main(String[] args) {
	        Scanner scan = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int num = scan.nextInt();

	        if (num <= 100) {
	            System.out.println("less than 100");

	            if (num >= 50) {
	                System.out.println("greater than 50");
	            } else {
	                System.out.println("less than 50");
	            }

	        } else {
	            System.out.println("greater than 100");
	        }
	    }
	}