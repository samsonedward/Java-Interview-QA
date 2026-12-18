package Conditional_Statements;

public class FibonacciSeries {
    public static void main(String[] args) {
        int count = 10;
        int first = 0;
        int second = 1;

        for (int i = 0; i < count; i++) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }
    }
}
