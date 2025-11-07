package contolstatmentwork;

import java.util.Scanner;

public class Work6 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scan.nextInt();

        if (number >= 100) {
            if (number == 100) {
                System.out.println("The number is equal to 100");
            } else {
                System.out.println("The number is greater than 100");
            }
        } else {
            System.out.println("The number is less than 100");
        }
    }
    }