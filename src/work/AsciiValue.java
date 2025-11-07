package work;
import java.util.Scanner;

public class AsciiValue {
	

	

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Scanner scan = new Scanner(System.in);

	        // Take character input
	        System.out.print("Enter a character: ");
	        char ch = scan.next().charAt(0);

	        // Print ASCII value
	        int ascii = (int) ch;
	        System.out.println("The ASCII value of '" + ch + "' is: " + ascii);

	        // Close scanner
	        scan.close();
		}

	}


