package contolstatmentwork;
import java.util.Scanner;

public class Work8 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Select a school:");
        System.out.println("1. School of Computer Science");
        System.out.println("2. School of Business");
        System.out.println("3. School of Engineering");
        System.out.print("Enter choice (1-3): ");
        int schoolChoice = scan.nextInt();

        switch (schoolChoice) {
            case 1: // School of Computer Science
                System.out.println("Select a department:");
                System.out.println("a. Department of Informatics");
                System.out.println("b. Department of Machine Learning");
                System.out.print("Enter choice (a/b): ");
                char csDept = scan.next().charAt(0);

                switch (csDept) {
                    case 'a':
                    case 'A':
                        System.out.println("You selected Department of Informatics");
                        break;
                    case 'b':
                    case 'B':
                        System.out.println("You selected Department of Machine Learning");
                        break;
                    default:
                        System.out.println("Invalid department choice!");
                }
                break;

            case 2: // School of Business
                System.out.println("Select a department:");
                System.out.println("a. Department of Commerce");
                System.out.println("b. Department of Purchasing");
                System.out.print("Enter choice (a/b): ");
                char businessDept = scan.next().charAt(0);

                switch (businessDept) {
                    case 'a':
                    case 'A':
                        System.out.println("You selected Department of Commerce");
                        break;
                    case 'b':
                    case 'B':
                        System.out.println("You selected Department of Purchasing");
                        break;
                    default:
                        System.out.println("Invalid department choice!");
                }
                break;

            case 3: // School of Engineering
                System.out.println("Select a department:");
                System.out.println("a. Department of Mechanical Engineering");
                System.out.println("b. Department of Mechatronics Engineering");
                System.out.print("Enter choice (a/b): ");
                char engDept = scan.next().charAt(0);

                switch (engDept) {
                    case 'a':
                    case 'A':
                        System.out.println("You selected Department of Mechanical Engineering");
                        break;
                    case 'b':
                    case 'B':
                        System.out.println("You selected Department of Mechatronics Engineering");
                        break;
                    default:
                        System.out.println("Invalid department choice!");
                }
                break;

            default:
                System.out.println("Invalid school choice!");
        }
    }
    }