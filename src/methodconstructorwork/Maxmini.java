package methodconstructorwork;
import java.util.Scanner;


public class Maxmini {
	
	    public static int findMaximum(int a, int b, int c) {
	        if (a >= b && a >= c)
	            return a;
	        else if (b >= a && b >= c)
	            return b;
	        else
	            return c;
	    }

	   
	    public static int findMinimum(int a, int b, int c) {
	        if (a <= b && a <= c)
	            return a;
	        else if (b <= a && b <= c)
	            return b;
	        else
	            return c;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter first number: ");
	        int num1 = sc.nextInt();

	        System.out.print("Enter second number: ");
	        int num2 = sc.nextInt();

	        System.out.print("Enter third number: ");
	        int num3 = sc.nextInt();

	        int max = findMaximum(num1, num2, num3);
	        int min = findMinimum(num1, num2, num3);

	        System.out.println("Maximum number: " + max);
	        System.out.println("Minimum number: " + min);

	        sc.close();
	    }
	}


