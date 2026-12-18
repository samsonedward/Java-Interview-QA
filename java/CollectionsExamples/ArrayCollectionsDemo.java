package CollectionsExamples;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ArrayCollectionsDemo {
    public static void main(String[] args) {
        int[] numbers = {4, 2, 4, 1, 2, 5};
        List<Integer> numberList = new ArrayList<>();
        Map<Integer, Integer> frequencies = new LinkedHashMap<>();

        for (int number : numbers) {
            numberList.add(number);
            frequencies.put(number, frequencies.getOrDefault(number, 0) + 1);
        }

        Set<Integer> uniqueNumbers = new LinkedHashSet<>(numberList);
        List<Integer> sortedNumbers = new ArrayList<>(uniqueNumbers);
        Collections.sort(sortedNumbers);

        System.out.println("Array as a list: " + numberList);
        System.out.println("Unique numbers (original order): " + uniqueNumbers);
        System.out.println("Unique numbers (sorted): " + sortedNumbers);
        System.out.println("Element frequencies: " + frequencies);
    }
}
