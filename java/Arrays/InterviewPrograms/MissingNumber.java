package Arrays;
import java.util.Arrays;

public class MissingNumber {

    public static void main(String[] args) {
        int[] arr = {4, 2, 8, 9, 5,12};

        Arrays.sort(arr);
        int expected = 1;

        for (int num : arr) {
            while (expected < num) {
                System.out.println("Missing Number: " + expected);
                expected++;
            }
            expected++;
        }

        /*for (int i = 0; i < arr.length; i++) {
            if (arr[i] != i + 1) {
                System.out.println("Missing Number: " + (i + 1));
                break;

            }*/


        }
    }

