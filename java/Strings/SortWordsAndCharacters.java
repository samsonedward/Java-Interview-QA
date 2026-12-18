package Strings.InterviewPrograms;

import java.util.Arrays;

public class SortWordsAndCharacters {
    public static void main(String[] args) {
        String[] words = "selenium java automation testing".split("\\s+");
        Arrays.sort(words);

        char[] characters = "selenium".toCharArray();
        Arrays.sort(characters);

        System.out.println("Sorted words: " + Arrays.toString(words));
        System.out.println("Sorted characters: " + new String(characters));
    }
}
