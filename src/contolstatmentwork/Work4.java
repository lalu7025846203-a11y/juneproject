package contolstatmentwork;
import java.util.Scanner;

public class Work4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter your marks: ");
        int marks = scan.nextInt();

        if (marks > 90) {
            System.out.println("Grade: A");
        } else if (marks >= 70 && marks <= 89) {
            System.out.println("Grade: B");
        } else if (marks >= 50 && marks <= 69) {
            System.out.println("Grade: C");
        } else if ( marks < 50) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Invalid input.");
        }
    }
}