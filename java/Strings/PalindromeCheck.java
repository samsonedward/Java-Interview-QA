package Strings.InterviewPrograms;

public class PalindromeCheck {
    public static void main(String[] args) {
        String value = "Madam";
        String normalized = value.replaceAll("\\s+", "").toLowerCase();
        String reversed = new StringBuilder(normalized).reverse().toString();

        System.out.println(value + " is palindrome: " + normalized.equals(reversed));
    }
}
