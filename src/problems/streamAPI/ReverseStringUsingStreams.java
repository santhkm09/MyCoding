package problems.streamAPI;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseStringUsingStreams {
    public static void main(String[] args) {
        String str = "hello";

        // Reverse the string using streams
        String reversed = str.chars() // Get an IntStream of characters
                .mapToObj(c -> (char) c) // Convert int to Character
                .collect(Collectors.collectingAndThen(
                        Collectors.toList(), // Collect characters into a list -- primary collector
                        list -> {
                            Collections.reverse(list); // Reverse the list
                            return list.stream(); // Convert the list back to a stream
                        }
                ))
               // .map(String::valueOf) // Convert each character back to a string
                .map(s->String.valueOf((char) s))
                .collect(Collectors.joining()); // Join them to form the reversed string



/////////////////////////
        String input = "hello";

        String reverse = IntStream.rangeClosed(1, input.length())
                .mapToObj(i -> input.charAt(input.length() - i))
                .map(String::valueOf)
                .collect(Collectors.joining());

        System.out.println(reversed);  // "olleh"

        System.out.println("Original String: " + str);
        System.out.println("Reversed String: " + reversed);
    }
}
