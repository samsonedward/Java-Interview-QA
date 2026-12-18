package Arrays;


class MissingNumber_Array {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 6};  // Missing number is 5
        int missingNumber = 0;

        for (int i = 0; i < array.length - 1; i++) {
            if (array[i + 1] != array[i] + 1) {
                missingNumber = array[i] + 1;
                break;
            }
        }

        if (missingNumber != 0) {
            System.out.println("Missing number is: " + missingNumber);
        } else {
            System.out.println("No missing number found.");
        }
    }
}
