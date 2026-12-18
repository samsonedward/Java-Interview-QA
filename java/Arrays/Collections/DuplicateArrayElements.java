package Arrays.InterviewPrograms;

import java.util.LinkedHashMap;
import java.util.Map;

public class DuplicateArrayElements {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 2, 3, 3, 3};
        Map<Integer, Integer> counts = new LinkedHashMap<>();

        for (int number : numbers) {
            counts.put(number, counts.getOrDefault(number, 0) + 1);
        }

        counts.forEach((number, count) -> {
            if (count > 1) {
                System.out.println(number + " appears " + count + " times");
            }
        });
    }
}
