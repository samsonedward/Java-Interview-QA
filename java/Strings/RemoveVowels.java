package Strings.InterviewPrograms;

public class RemoveVowels {
    public static void main(String[] args) {
        String value = "Selenium Automation";
        String result = value.replaceAll("(?i)[aeiou]", "");

        System.out.println("After removing vowels: " + result);
    }
}
