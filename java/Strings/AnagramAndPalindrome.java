package Strings.InterviewPrograms;

import java.util.Arrays;

public class AnagramAndPalindrome {
    public static void main(String[] args) {
        String palindrome = "Madam";
        String first = "Listen";
        String second = "Silent";

        String normalizedPalindrome = palindrome.replaceAll("\\s+", "").toLowerCase();
        boolean isPalindrome = normalizedPalindrome.equals(
                new StringBuilder(normalizedPalindrome).reverse().toString());

        char[] firstCharacters = first.toLowerCase().toCharArray();
        char[] secondCharacters = second.toLowerCase().toCharArray();
        Arrays.sort(firstCharacters);
        Arrays.sort(secondCharacters);
        boolean isAnagram = Arrays.equals(firstCharacters, secondCharacters);

        System.out.println(palindrome + " is palindrome: " + isPalindrome);
        System.out.println(first + " and " + second + " are anagrams: " + isAnagram);
    }
}
