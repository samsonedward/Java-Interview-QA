package Conditional_Statements;

public class NumberPalindrome {
    public static void main(String[] args) {
        int original = 121;
        int number = original;
        int reversed = 0;

        while (number > 0) {
            reversed = reversed * 10 + number % 10;
            number /= 10;
        }

        System.out.println(original + " is palindrome: " + (reversed == original));
    }
}
