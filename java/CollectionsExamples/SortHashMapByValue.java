package CollectionsExamples;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class SortHashMapByValue {
    public static void main(String[] args) {
        Map<String, Integer> scores = new HashMap<>();
        scores.put("A", 80);
        scores.put("B", 95);
        scores.put("C", 70);

        LinkedHashMap<String, Integer> sorted = new LinkedHashMap<>();
        scores.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .forEach(entry -> sorted.put(entry.getKey(), entry.getValue()));

        System.out.println(sorted);
    }
}
