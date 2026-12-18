package Strings.InterviewPrograms;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateCharacters {
    public static void main(String[] args) {
        String value = "selenium";
        Set<Character> uniqueCharacters = new LinkedHashSet<>();

        for (char character : value.toCharArray()) {
            uniqueCharacters.add(character);
        }

        StringBuilder result = new StringBuilder();
        for (char character : uniqueCharacters) {
            result.append(character);
        }

        System.out.println(result);
    }
}
