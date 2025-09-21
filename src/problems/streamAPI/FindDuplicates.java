package problems.streamAPI;

import java.util.*;
import java.util.stream.Collectors;
/*
import java.util.stream.Collectors;
// Remove duplicate characters
public class RemoveDuplicates {
    public static void main(String[] args) {
        String input = "aabbccddeeff";
        String result = input.chars() // Convert String to IntStream
                .distinct() // Remove duplicate characters
                .mapToObj(c -> String.valueOf((char) c)) // Convert int to String
                .collect(Collectors.joining()); // Join characters back to a string

        System.out.println(result); // Output: "abcdef"
    }
}
 */

/*
import java.util.LinkedHashSet;

 public static String removeDuplicates(String str) {
        LinkedHashSet<Character> set = new LinkedHashSet<>();
        for (char c : str.toCharArray()) {
            set.add(c);
        }
        StringBuilder sb = new StringBuilder();
        for (char c : set) {
            sb.append(c);
        }
        return sb.toString();
    }
}
 */
public class FindDuplicates {
    public static void main(String[] args) {
        List<String> items = Arrays.asList("Apple", "Banana", "Orange", "Apple", "Grapes", "Banana");
        Set<String> set = new HashSet<>();
        Set<String> duplicates = items.stream()
                .filter(dupp-> !set.add(dupp))
                .collect(Collectors.toSet());
        Map<String, Long> map = items
                .stream()
                        .collect(Collectors.groupingBy(s->s, Collectors.counting()))
                                .entrySet()
                                        .stream()
                .filter(e->e.getValue()>1)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

//                .collect(Collectors.groupingBy(item -> item, Collectors.counting()))
//                .entrySet().stream()
//                .filter(entry -> entry.getValue() > 1)
//                .map(Map.Entry::getKey)
//                .collect(Collectors.toSet());

       // System.out.println("Duplicate items: " + duplicates);
    }
}
