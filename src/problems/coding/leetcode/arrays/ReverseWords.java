package problems.coding.leetcode.arrays;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
//Interview question-- infosys




public class ReverseWords {
    static String reverseWords(String s){
        String[] split = s.split(" ");
        StringBuilder result = new StringBuilder();
        for(int i = split.length-1; i>=0; i--){
           result.append(split[i]);
            if(i!=0){
                result.append(" ");
            }
        }
        String reverse = result.toString();
        return reverse;
    }
    public static String reverseWords2(String sentence) {
        // Split the sentence into words
        List<String> words = Arrays.asList(sentence.split(" "));

        // Reverse the list of words
        Collections.reverse(words);

        // Join the reversed list into a single string
        return String.join(" ", words);
    }
    public static void main(String[] args) {
        String s = "santhosh is crazy";
        System.out.println(reverseWords(s));
        System.out.println(reverseWords2(s));
    }
}
