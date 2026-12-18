package Arrays.InterviewPrograms;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateArray {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 2, 3, 4, 3};
        Set<Integer> unique = new LinkedHashSet<>();

        for (int number : numbers) {
            unique.add(number);
        }

        int[] result = unique.stream()
                .mapToInt(Integer::intValue)
                .toArray();

        System.out.println(Arrays.toString(result));
    }
}
