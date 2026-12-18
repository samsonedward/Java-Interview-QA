package Strings;
import java.util.*;

/*Returns the current count if the word already exists.
Returns 0 if the word is not present.
Then we add 1 to increment the count.*/

public class CountOccurrencesofEachWord {

     public static void main(String[] args) {

         String sentence = "Selenium Automation or Play Wright";

         String[] words = sentence.split(" ");

         Map<String, Integer> wordCount = new HashMap<>();

         for (String word : words) {
             wordCount.put(word,
                     wordCount.getOrDefault(word, 0) + 1);
         }

         for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
             System.out.println(entry.getKey() + " = " + entry.getValue());

    }
     }

        }