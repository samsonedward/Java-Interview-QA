package Strings;

import java.util.HashMap;
import java.util.Map;

public class CharacterOccurrencesusingmap {

    public static void main(String[] args) {
        String input = "Selenium Automation";
        countCharacterOccurrences(input);
    }

    public static void countCharacterOccurrences(String str) {
        Map<Character, Integer> charCount = new HashMap<>();

        // Count frequency of each character
        for (char c : str.toCharArray()) {
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
        }

        System.out.println("Character occurrences in \"" + str + "\":");
        for (Map.Entry<Character, Integer> entry : charCount.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }
}
