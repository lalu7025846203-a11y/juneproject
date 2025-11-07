package methodconstructorwork;

import java.util.Scanner;

public class PrimeCheck {

    // Method to check if a number is prime
    public static boolean isPrime(int num) {
        if (num <= 1)
            return false; // numbers less than or equal to 1 are not prime

        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0)
                return false; // divisible by some number other than 1 and itself
        }

        return true; // prime number
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        // Check and display result
        if (isPrime(number))
            System.out.println(number + " is a prime number.");
        else
            System.out.println(number + " is not a prime number.");

        sc.close();
    }
}

