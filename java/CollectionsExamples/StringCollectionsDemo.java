package Strings.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class StringCollectionsDemo {
    public static void main(String[] args) {
        String text = "java collections make java practice useful";
        String[] words = text.split("\\s+");
        Set<String> uniqueWords = new LinkedHashSet<>();
        Map<Character, Integer> characterFrequencies = new LinkedHashMap<>();

        for (String word : words) {
            uniqueWords.add(word);
        }

        for (char character : text.replace(" ", "").toCharArray()) {
            characterFrequencies.put(
                    character,
                    characterFrequencies.getOrDefault(character, 0) + 1);
        }

        List<String> sortedWords = new ArrayList<>(uniqueWords);
        Collections.sort(sortedWords);

        System.out.println("Unique words (original order): " + uniqueWords);
        System.out.println("Unique words (sorted): " + sortedWords);
        System.out.println("Character frequencies (excluding spaces): " + characterFrequencies);
    }
}
