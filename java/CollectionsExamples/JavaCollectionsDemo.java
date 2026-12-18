package CollectionsExamples;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class JavaCollectionsDemo {
    public static void main(String[] args) {
        demonstrateArrayCollections();
        demonstrateStringCollections();
    }

    private static void demonstrateArrayCollections() {
        int[] numbers = {3, 1, 3, 2, 1};
        List<Integer> numberList = new ArrayList<>();
        Set<Integer> uniqueNumbers = new HashSet<>();
        Map<Integer, Integer> numberCounts = new HashMap<>();

        for (int number : numbers) {
            numberList.add(number);
            uniqueNumbers.add(number);
            numberCounts.put(number, numberCounts.getOrDefault(number, 0) + 1);
        }

        System.out.println("Array as List: " + numberList);
        System.out.println("Unique array values as Set: " + uniqueNumbers);
        System.out.println("Array value counts as Map: " + numberCounts);
    }

    private static void demonstrateStringCollections() {
        String text = "java collections";
        List<Character> characters = new ArrayList<>();
        Set<Character> uniqueCharacters = new HashSet<>();
        Map<Character, Integer> characterCounts = new HashMap<>();

        for (char character : text.replace(" ", "").toCharArray()) {
            characters.add(character);
            uniqueCharacters.add(character);
            characterCounts.put(
                    character,
                    characterCounts.getOrDefault(character, 0) + 1);
        }

        System.out.println("String characters as List: " + characters);
        System.out.println("Unique string characters as Set: " + uniqueCharacters);
        System.out.println("String character counts as Map: " + characterCounts);
    }
}
