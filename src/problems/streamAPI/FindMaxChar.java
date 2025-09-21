package problems.streamAPI;

import java.util.*;
import java.util.stream.Collectors;

public class FindMaxChar {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

        int max = numbers.stream()
                .max(Integer::compareTo) // Find the maximum
                .orElseThrow(() -> new RuntimeException("List is empty"));

        System.out.println("Max Number: " + max);
        System.out.println("-------------------------");

        List<String> words = Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple");

        Map<String, Long> wordCount = words.stream()
                .collect(Collectors.groupingBy(word -> word, Collectors.counting())); // Count occurrences

        System.out.println("Word Frequencies: " + wordCount);
    }
}
/*
Given a list of strings, group them by their length.
import java.util.*;
import java.util.stream.Collectors;

public class GroupByLength {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("cat", "dog", "elephant", "rat", "bat", "cow");

        Map<Integer, List<String>> groupedByLength = words.stream()
            .collect(Collectors.groupingBy(String::length)); // Group by length

        System.out.println("Grouped by Length: " + groupedByLength);
    }
}

import java.util.*;
import java.util.stream.Collectors;

public class WordFrequency {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple");

        Map<String, Long> wordCount = words.stream()
            .collect(Collectors.groupingBy(word -> word, Collectors.counting())); // Count occurrences

        System.out.println("Word Frequencies: " + wordCount);
    }
}


 */