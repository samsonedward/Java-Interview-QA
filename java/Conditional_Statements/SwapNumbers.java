package Conditional_Statements;

public class SwapNumbers {
    public static void main(String[] args) {
        int first = 10;
        int second = 20;

        first = first + second;
        second = first - second;
        first = first - second;

        System.out.println("After swapping: first=" + first + ", second=" + second);
    }
}
