package Arrays.InterviewPrograms;

public class SecondLargestNumber {
    public static void main(String[] args) {
        int[] numbers = {12, 35, 1, 10, 34, 35};
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int number : numbers) {
            if (number > largest) {
                secondLargest = largest;
                largest = number;
            } else if (number > secondLargest && number != largest) {
                secondLargest = number;
            }
        }

        System.out.println("Second largest: " + secondLargest);
    }
}
