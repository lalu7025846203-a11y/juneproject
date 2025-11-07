package work;

public class Multipicationtable {
	
    public static void main(String[] args) {
        
        int[] numbers = {24, 50, 29};
        int i;

        // Using FOR loop
        System.out.println("=== Multiplication Table using FOR loop ===");
        for (int num : numbers) {
            System.out.println("\nTable of " + num);
            for (i = 1; i <= 10; i++) {
                System.out.println(num + " x " + i + " = " + (num * i));
            }
        }

        // Using WHILE loop
        System.out.println("\n=== Multiplication Table using WHILE loop ===");
        for (int num : numbers) {
            System.out.println("\nTable of " + num);
            i = 1;
            while (i <= 10) {
                System.out.println(num + " x " + i + " = " + (num * i));
                i++;
            }
        }

        // Using DO-WHILE loop
        System.out.println("\n=== Multiplication Table using DO-WHILE loop ===");
        for (int num : numbers) {
            System.out.println("\nTable of " + num);
            i = 1;
            do {
                System.out.println(num + " x " + i + " = " + (num * i));
                i++;
            } while (i <= 10);
        }
    }
}
	            
	        




