package Arrays.InterviewPrograms;

import java.util.ArrayList;
import java.util.List;

public class OddEvenArray {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6};
        List<Integer> odd = new ArrayList<>();
        List<Integer> even = new ArrayList<>();

        for (int number : numbers) {
            if (number % 2 == 0) even.add(number);
            else odd.add(number);
        }

        System.out.println("Even=" + even);
        System.out.println("Odd=" + odd);
    }
}
