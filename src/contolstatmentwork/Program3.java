package contolstatmentwork;

public class Program3 {

    public static void main(String[] args) {
        int a = 25;
        int b = 39;

        if (a != b) {
            System.out.println(a + " is not equal to " + b + ": true");

            if (a < b) {
                System.out.println(a + " is less than " + b + ": true");

                if (a <= b) {
                    System.out.println(a + " is less than or equal to " + b + ": true");
                } else {
                    System.out.println(a + " is less than or equal to " + b + ": false");
                }

            } else {
                System.out.println(a + " is less than " + b + ": false");
                System.out.println(a + " is less than or equal to " + b + ": false");
            }

        } else {
            System.out.println(a + " is not equal to " + b + ": false");
            System.out.println(a + " is less than " + b + ": false");
            System.out.println(a + " is less than or equal to " + b + ": true"); 
        }
    }
}