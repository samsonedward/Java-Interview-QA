package Strings.InterviewPrograms;

public class VowelAndDigitCount {
    public static void main(String[] args) {
        String value = "Automation 2026";
        int vowels = 0;
        int digits = 0;

        for (char character : value.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(character) >= 0) {
                vowels++;
            } else if (Character.isDigit(character)) {
                digits++;
            }
        }

        System.out.println("Vowels: " + vowels + ", Digits: " + digits);
    }
}
