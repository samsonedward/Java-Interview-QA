package Strings.InterviewPrograms;

import java.util.LinkedHashSet;
import java.util.Set;

public class StringIntersectionAndUnion {
    public static void main(String[] args) {
        String firstInput = "1,2,3,4";
        String secondInput = "3,4,5,6";
        Set<String> first = new LinkedHashSet<>(java.util.Arrays.asList(firstInput.split("[,]")));
        Set<String> second = new LinkedHashSet<>(java.util.Arrays.asList(secondInput.split("[,]")));

        Set<String> intersection = new LinkedHashSet<>(first);
        intersection.retainAll(second);

        Set<String> union = new LinkedHashSet<>(first);
        union.addAll(second);

        System.out.println("Intersection: " + intersection);
        System.out.println("Union: " + union);
    }
}
