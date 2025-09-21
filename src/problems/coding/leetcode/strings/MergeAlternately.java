package problems.coding.leetcode.strings;

//You are given two strings word1 and word2. Merge the strings by adding letters in alternating order, starting with word1.
// If a string is longer than the other, append the additional letters onto the end of the merged string.
public class MergeAlternately {
    static String merge(String a, String b){
        StringBuilder merged = new StringBuilder();
        int i = 0, j = 0;
        // Add alternating characters from both strings
       while (i < a.length() && j < b.length()){
          merged.append(a.charAt(i++));
          merged.append(b.charAt(j++));
       }
        // Append the remaining characters from word1, if any
       while (i < a.length()){
           merged.append(a.charAt(i++));
       }
        // Append the remaining characters from word2, if any
        while (j < a.length()){
            merged.append(b.charAt(j++));
        }
        return merged.toString();
    }
    public static void main(String[] args) {
        String word1= "abc";
        String word2= "pqr";
        System.out.println(merge(word1, word2));
    }
}
