package methodsandconstructor;

import java.util.Scanner;

public class AreaScanner {
	public void area() {
		        // Function with no return type, takes input using Scanner
		        Scanner scanner = new Scanner(System.in);

		        System.out.print("Enter the radius of the circle: ");
		        int radius = scanner.nextInt();

		        double area = Math.PI * radius * radius; // Using Math.PI for precision

		        System.out.println("Area of the circle: " + area);

		        scanner.close();
		    }

		    public static void main(String[] args) {
		    	AreaScanner obj = new AreaScanner();
		        obj.area();
		    }
		}

	