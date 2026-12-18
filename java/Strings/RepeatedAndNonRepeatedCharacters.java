package Strings.InterviewPrograms;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class RepeatedAndNonRepeatedCharacters {
    public static void main(String[] args) {
        String text = "automation";
        Map<Character, Integer> counts = new LinkedHashMap<>();
        Set<Character> repeated = new LinkedHashSet<>();

        for (char character : text.toCharArray()) {
            counts.put(character, counts.getOrDefault(character, 0) + 1);
        }

        Character firstNonRepeated = null;
        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > 1) repeated.add(entry.getKey());
            else if (firstNonRepeated == null) firstNonRepeated = entry.getKey();
        }

        System.out.println("Repeated characters: " + repeated);
        System.out.println("First non-repeated character: "
                + (firstNonRepeated == null ? "Not found" : firstNonRepeated));
    }
}
