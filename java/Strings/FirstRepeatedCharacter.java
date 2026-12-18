package Strings.InterviewPrograms;

import java.util.LinkedHashSet;
import java.util.Set;

public class FirstRepeatedCharacter {
    public static void main(String[] args) {
        String value = "automation";
        Set<Character> seen = new LinkedHashSet<>();

        for (char character : value.toCharArray()) {
            if (!seen.add(character)) {
                System.out.println("First repeated character: " + character);
                return;
            }
        }

        System.out.println("No repeated character found");
    }
}
