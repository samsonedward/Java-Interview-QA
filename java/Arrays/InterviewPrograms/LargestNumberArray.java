package Arrays;

public class LargestNumberArray {


        public static void main(String[] args) {

            int[] arr = {10, 25, 40, 5, 30};
            int largest = arr[0];

            for (int i = 1; i < arr.length; i++) {
                if (arr[i] > largest) {
                    largest = arr[i];
                }
            }

            System.out.println("Largest Number = " + largest);
        }
    }



