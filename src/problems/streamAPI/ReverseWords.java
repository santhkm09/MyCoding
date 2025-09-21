package problems.streamAPI;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ReverseWords {
    public static void main(String[] args) {
        String sentence ="Hello World";
     //  List<String> words = Arrays.asList(sentence.split(" "));
       String reversed =  Arrays.stream(sentence.split(" "))
                .collect(Collectors.collectingAndThen(
                        Collectors.toList(),
                        list ->{
                            Collections.reverse(list);
                            return list;
                        }

                ))
                .stream()
                .collect(Collectors.joining(" "));


        System.out.println(sentence);
        System.out.println(reversed);
    }
}
