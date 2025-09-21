package problems.coding.leetcode.strings;

import java.util.LinkedHashSet;
import java.util.stream.Collectors;

public class DuplicateCharacter {
    public static void main(String[] args) {
        String name= "perseverance";
        String dup = duplicate(name);
        System.out.println(dup);
        // Using Streams
        String dupS = duplicateStreams(name);
        System.out.println("With the help of streams: "+ dupS);
    }



    private static String duplicate(String name) {
        LinkedHashSet<Character> set = new LinkedHashSet<>();

        for(char ch : name.toCharArray()){
            set.add(ch);
        }
        StringBuilder result = new StringBuilder();
        for(char ch: set){
            result.append(ch);
        }

        return result.toString();
    }
    private static String duplicateStreams(String name) {
        return  name.chars() // Convert to IntStream
                .distinct() // Remove duplicates
              //  .mapToObj(c-> String.valueOf((char)c))
                  .mapToObj(Character::toString)
                //.mapToObj(String::valueOf)
                .collect(Collectors.joining()); // Join as a string

    }
}
