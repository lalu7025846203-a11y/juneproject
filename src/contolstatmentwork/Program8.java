package contolstatmentwork;

public class Program8 {
	
    public static void main(String[] args) {
        int[] numbers = {1, 4, 17, 7, 25, 3, 100};

        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }

        double average = (double) sum / numbers.length;
        System.out.println("Original Array:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println("\nThe average of the said array is: " + average);

        System.out.println("The numbers in the said array that are greater than the average are:");
        for (int num : numbers) {
            if (num > average) {
                System.out.println(num);
            }
        }
    }
}