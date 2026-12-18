package Arrays.InterviewPrograms;

import java.util.LinkedHashSet;
import java.util.Set;

public class ArrayUnion {
    public static void main(String[] args) {
        int[] first = {1, 2, 3};
        int[] second = {3, 4, 5};
        Set<Integer> union = new LinkedHashSet<>();

        for (int number : first) union.add(number);
        for (int number : second) union.add(number);

        System.out.println(union);
    }
}
