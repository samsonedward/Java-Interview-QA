package Strings.InterviewPrograms;

import java.util.LinkedHashMap;
import java.util.Map;

public class CountWordsInString {
    public static void main(String[] args) {
        String sentence = "java selenium java test";
        Map<String, Integer> counts = new LinkedHashMap<>();

        for (String word : sentence.toLowerCase().split("\\s+")) {
            counts.put(word, counts.getOrDefault(word, 0) + 1);
        }

        System.out.println(counts);
    }
}
