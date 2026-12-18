package Strings.InterviewPrograms;

import java.util.LinkedHashMap;
import java.util.Map;

public class CharacterAndWordCount {
    public static void main(String[] args) {
        String text = "java selenium java";
        Map<Character, Integer> characters = new LinkedHashMap<>();

        for (char character : text.replace(" ", "").toCharArray()) {
            characters.put(character, characters.getOrDefault(character, 0) + 1);
        }

        Map<String, Integer> words = new LinkedHashMap<>();
        for (String word : text.toLowerCase().split("\\s+")) {
            words.put(word, words.getOrDefault(word, 0) + 1);
        }

        System.out.println("Character counts: " + characters);
        System.out.println("Word counts: " + words);
    }
}
