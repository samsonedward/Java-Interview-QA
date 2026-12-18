package Arrays.InterviewPrograms;

public class LargestAndSmallestArray {
    public static void main(String[] args) {
        int[] numbers = {42, 7, 19, 100, 3};
        int largest = numbers[0];
        int smallest = numbers[0];

        for (int number : numbers) {
            largest = Math.max(largest, number);
            smallest = Math.min(smallest, number);
        }

        System.out.println("Largest=" + largest + ", Smallest=" + smallest);
    }
}
