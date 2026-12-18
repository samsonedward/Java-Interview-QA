package Strings.InterviewPrograms;

import java.util.Arrays;

public class ReverseArrayAndString {
    public static void main(String[] args) {
        String text = "automation";
        String reversedText = new StringBuilder(text).reverse().toString();

        String[] words = "Java Selenium API".split("\\s+");
        for (int left = 0, right = words.length - 1; left < right; left++, right--) {
            String temporary = words[left];
            words[left] = words[right];
            words[right] = temporary;
        }

        System.out.println("Reversed string: " + reversedText);
        System.out.println("Reversed string array: " + Arrays.toString(words));
    }
}
