package Strings.InterviewPrograms;

import java.util.Arrays;

public class StringPermutationCheck {
    public static void main(String[] args) {
        String first = "abcd";
        String second = "dcba";

        char[] firstCharacters = first.toCharArray();
        char[] secondCharacters = second.toCharArray();
        Arrays.sort(firstCharacters);
        Arrays.sort(secondCharacters);

        System.out.println("Permutations: "
                + Arrays.equals(firstCharacters, secondCharacters));
    }
}
