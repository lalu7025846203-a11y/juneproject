package work;

public class CompareNumber {
	
    public static void main(String[] args) {
        int a = 25;
        int b = 39;

        boolean result = a != b;
        System.out.println("25 is not equal to 39: " + result);

        boolean result1 = a < b;
        System.out.println("25 is less than 39: " + result1);
        
        boolean result2 = a <= b;
        System.out.println("25 is less than or equal to 39: " + result2);
    }
}