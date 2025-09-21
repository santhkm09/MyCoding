package problems.coding.leetcode.strings;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeating {
    public static void main(String[] args) {
        String input = "swiss";
        System.out.println("First Non-Repeating Character: " + findFirstNonRepeating(input));
    }

    public static char findFirstNonRepeating(String str) {
        Map<Character, Integer> map = new LinkedHashMap<>();
        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        return '\0'; // Return null character if no unique character is found
    }
}

/*
import java.util.*;
import java.util.stream.Collectors;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        String str = "swiss";

        Optional<Character> firstNonRepeating = str.chars()
            .mapToObj(c -> (char) c)
            .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting())) // Group by char
            .entrySet().stream()
            .filter(entry -> entry.getValue() == 1) // Filter non-repeating characters
            .map(Map.Entry::getKey) // Get the character
            .findFirst(); // Get the first non-repeating character

        System.out.println("First Non-Repeating Character: " + firstNonRepeating.orElse(null));
    }
}



 */