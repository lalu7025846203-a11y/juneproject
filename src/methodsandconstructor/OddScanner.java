package methodsandconstructor;

import java.util.Scanner;

public class OddScanner {
// Function with return type and no parameter
		public String oddOrEven() {
			Scanner scanner = new Scanner(System.in);
			System.out.print("Enter a number: ");
			int num = scanner.nextInt();

			String result = (num % 2 == 0) ? "even" : "odd";
			
			scanner.close(); // Close scanner (good practice)
			return result; // Returning the result
		}

		public static void main(String[] args) {
			OddScanner obj = new OddScanner();

			System.out.println("Answer = " + obj.oddOrEven());

			// or
			// String newexp = obj.oddEven();
			// System.out.println(newexp);
		}
	

	}


