package Conditional_Statements;

public class PrimeNumberCheck {
    public static void main(String[] args) {
        int number = 29;
        boolean prime = number >= 2;

        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                prime = false;
                break;
            }
        }

        System.out.println(number + " is prime: " + prime);
    }
}
