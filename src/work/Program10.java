package work;

public class Program10 {
    public static void main(String[] args) {

        int result = (101 + 0) / 3;
        System.out.println("The result of (101 + 0) / 3 is: " + result);

        double result1 = 3.0e-6 * 10000000.1;
        System.out.println("The result of the expression 3.0e-6 * 10000000.1 is: " + result1);

        boolean result2 = true && true;
        System.out.println("The result of the expression true && true is: " + result2);

        boolean result3 = false && true;
        System.out.println("The result of the expression false && true is: " + result3);

        boolean result4 = (false && false) || (true && true);
        System.out.println("The result of the expression (false && false) || (true && true) is: " + result4);

        boolean result5 = (false || false) && (true && true);
        System.out.println("The result of the expression (false || false) && (true && true) is: " + result5);
    }
}