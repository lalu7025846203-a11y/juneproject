package contolstatmentwork;

public class Work9 {
    public static void main(String[] args) {
        System.out.println("Armstrong numbers between 1 and 500 are:\n");
        for (int number = 1; number <= 500; number++) {
            int Number = number;
            int sum = 0;
            StringBuilder num = new StringBuilder();

            while (Number > 0) {
                int digit = Number % 10;
                sum += digit * digit * digit;

                num.insert(0, "(" + digit + " * " + digit + " * " + digit + ")");
                if (Number >= 10) {
                    num.insert(0, " + ");
                }

                Number /= 10;
            }

            if (sum == number) {
                System.out.println(number + " = " + num.toString());
            }
        }
    }
    }