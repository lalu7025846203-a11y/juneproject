package exceptionpkg;

import java.util.Scanner;

public class Tryexcp {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = scan.nextInt();

        try {
            if (age <= 18) {
                throw new AgeLimitException("Invalid Age: must be above 18");
            } else {
                System.out.println("Welcome!");
            }
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("Hai");
        scan.close();
    }
}