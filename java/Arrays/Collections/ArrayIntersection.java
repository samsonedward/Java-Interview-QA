package Arrays.Collections;

import java.util.LinkedHashSet;
import java.util.Set;

public class ArrayIntersection {
    public static void main(String[] args) {
        int[] first = {1, 2, 3, 4};
        int[] second = {3, 4, 5, 6};
        Set<Integer> firstSet = new LinkedHashSet<>();

        for (int number : first) {
            firstSet.add(number);
        }

        Set<Integer> intersection = new LinkedHashSet<>();
        for (int number : second) {
            if (firstSet.contains(number)) {
                intersection.add(number);
            }
        }

        System.out.println("Intersection: " + intersection);
    }
}
