package Strings.InterviewPrograms;

public class StringLargestSmallest {
    public static void main(String[] args) {
        String input = "42 7 19 100 3";
        String[] parts = input.trim().split("\\s+");
        int largest = Integer.parseInt(parts[0]);
        int smallest = largest;
        Integer secondLargest = null;

        for (String part : parts) {
            int number = Integer.parseInt(part);
            if (number > largest) {
                secondLargest = largest;
                largest = number;
            } else if (number < smallest) {
                smallest = number;
            } else if (number != largest && (secondLargest == null || number > secondLargest)) {
                secondLargest = number;
            }
        }

        System.out.println("Largest: " + largest);
        System.out.println("Smallest: " + smallest);
        System.out.println("Second largest: " + (secondLargest == null ? "Not found" : secondLargest));
    }
}
