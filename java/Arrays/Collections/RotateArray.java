package Arrays.InterviewPrograms;

import java.util.Arrays;

public class RotateArray {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        int positions = 2;

        positions %= numbers.length;
        for (int rotation = 0; rotation < positions; rotation++) {
            int first = numbers[0];
            for (int i = 0; i < numbers.length - 1; i++) {
                numbers[i] = numbers[i + 1];
            }
            numbers[numbers.length - 1] = first;
        }

        System.out.println(Arrays.toString(numbers));
    }
}
