package Strings.InterviewPrograms;

import java.util.Arrays;

public class AnagramCheck {
    public static void main(String[] args) {
        String first = "listen";
        String second = "silent";

        char[] firstCharacters = first.replaceAll("\\s", "").toLowerCase().toCharArray();
        char[] secondCharacters = second.replaceAll("\\s", "").toLowerCase().toCharArray();

        Arrays.sort(firstCharacters);
        Arrays.sort(secondCharacters);

        System.out.println(first + " and " + second + " are anagrams: "
                + Arrays.equals(firstCharacters, secondCharacters));
    }
}
