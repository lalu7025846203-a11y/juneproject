package contolstatmentwork;


public class Work10 {
	
    public static void main(String[] args) {
        int[] numbers = {24, 50, 29};
        int limit = 10;

        System.out.println("Multiplication Tables using FOR loop:\n");
        for (int num : numbers) {
            System.out.println("Table of " + num + ":");
            for (int i = 1; i <= limit; i++) {
                System.out.println(num + " x " + i + " = " + (num * i));
            }
            System.out.println();
        }
        System.out.println("Multiplication Tables using WHILE loop:\n");
        for (int num : numbers) {
            System.out.println("Table of " + num + ":");
            int i = 1;
            while (i <= limit) {
                System.out.println(num + " x " + i + " = " + (num * i));
                i++;
            }
            System.out.println();
        }
        System.out.println("Multiplication Tables using DO-WHILE loop:\n");
        for (int num : numbers) {
            System.out.println("Table of " + num + ":");
            int i = 1;
            do {
                System.out.println(num + " x " + i + " = " + (num * i));
                i++;
            } while (i <= limit);
            System.out.println();
        }
    }
}