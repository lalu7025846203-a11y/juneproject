package stringwork;

import java.util.Scanner;

public class SwapTwoString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input two strings
        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        System.out.println("\nBefore swapping:");
        System.out.println("String 1 = " + str1);
        System.out.println("String 2 = " + str2);

        // Swap without using a third variable
        str1 = str1 + str2;             // Combine both strings
        str2 = str1.substring(0, str1.length() - str2.length());
        str1 = str1.substring(str2.length());

        System.out.println("\nAfter swapping:");
        System.out.println("String 1 = " + str1);
        System.out.println("String 2 = " + str2);

        sc.close();
    }
}
