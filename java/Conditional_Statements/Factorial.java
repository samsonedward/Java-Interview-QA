package Conditional_Statements;

public class Factorial {
    public static void main(String[] args) {
        int number = 5;
        int result = 1;

        for (int i = 2; i <= number; i++) {
            result *= i;
        }

        System.out.println("Factorial of " + number + " is " + result);
    }
}
