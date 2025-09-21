package problems.streamAPI;

import java.util.*;

public class FindLongestWord {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date");

        String longestWord = words.stream()
                .reduce((word1, word2) -> word1.length() > word2.length() ? word1 : word2)
                .orElse("");

        System.out.println("Longest Word: " + longestWord);
    }
}
