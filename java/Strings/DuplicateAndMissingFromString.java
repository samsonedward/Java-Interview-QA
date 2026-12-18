package Strings.InterviewPrograms;

import java.util.LinkedHashSet;
import java.util.Set;

public class DuplicateAndMissingFromString {
    public static void main(String[] args) {
        String input = "1 2 2 4 5";
        Set<Integer> duplicates = new LinkedHashSet<>();
        Set<Integer> numbers = new LinkedHashSet<>();

        for (String value : input.split("\\s+")) {
            int number = Integer.parseInt(value);
            if (!numbers.add(number)) duplicates.add(number);
        }

        Set<Integer> missing = new LinkedHashSet<>();
        for (int number = 1; number <= 5; number++) {
            if (!numbers.contains(number)) missing.add(number);
        }

        System.out.println("Duplicates: " + duplicates);
        System.out.println("Missing: " + missing);
    }
}
