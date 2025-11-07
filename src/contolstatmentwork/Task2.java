package contolstatmentwork;

import java.util.Scanner;

public class Task2 {

	public static void main(String[] args) {

		        Scanner scan = new Scanner(System.in);

		        System.out.print("Enter age: ");
		        int age = scan.nextInt();

		        System.out.print("Enter weight: ");
		        int weight = scan.nextInt();

		        if (age >= 18) {
		            if (weight >= 50) {
		                System.out.println("Eligible to donate blood");
		            } else {
		                System.out.println("Not eligible to donate blood");
		            }
		        } else {
		            System.out.println("Not eligible to donate blood");
		        }

		    }
		}