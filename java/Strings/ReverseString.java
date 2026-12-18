package Strings.InterviewPrograms;

public class ReverseString {
    public static void main(String[] args) {
        String value = "Automation";
        String reversed = new StringBuilder(value).reverse().toString();
        System.out.println("Reversed string: " + reversed);
    }
}
