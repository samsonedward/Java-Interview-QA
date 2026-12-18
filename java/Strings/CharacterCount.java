package Strings.InterviewPrograms;

import java.util.LinkedHashMap;
import java.util.Map;

public class CharacterCount {
    public static void main(String[] args) {
        String value = "automation";
        Map<Character, Integer> counts = new LinkedHashMap<>();

        for (char character : value.toLowerCase().toCharArray()) {
            counts.put(character, counts.getOrDefault(character, 0) + 1);
        }

        System.out.println(counts);
    }
}
