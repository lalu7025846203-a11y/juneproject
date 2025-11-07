package stringwork;

import java.util.Scanner;

public class CountString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

                System.out.print("Enter a string: ");
        String str = sc.nextLine();

                String noSpaces = str.replace(" ", "");

                int count = noSpaces.length();

        System.out.println("Total number of characters (excluding spaces): " + count);

        sc.close();
    }
}
