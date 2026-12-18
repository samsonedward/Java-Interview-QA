package Strings.InterviewPrograms;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        String value = "automation";
        Map<Character, Integer> counts = new LinkedHashMap<>();

        for (char character : value.toLowerCase().toCharArray()) {
            counts.put(character, counts.getOrDefault(character, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println("First non-repeating character: " + entry.getKey());
                return;
            }
        }

        System.out.println("No non-repeating character found");
    }
}
