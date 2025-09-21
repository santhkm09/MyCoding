package problems.coding.leetcode.strings;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/*
Given a string s and an integer k, return the maximum number of vowel letters in any substring of s with length k.

Vowel letters in English are 'a', 'e', 'i', 'o', and 'u'.
Example 1:

Input: s = "abciiidef", k = 3
Output: 3
Explanation: The substring "iii" contains 3 vowel letters.
 */
public class MaxVowels {
    //Sliding Window Basics: Use a fixed-size window of length k that "slides" through the string.
    static int maxVowels(String s, int k){
        Set<Character> vowels = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'));
        int maxVowels = 0;
        int currentVowels = 0;
        // Count vowels in the first window of size k
        for (int i = 0; i < k; i++) {
            if (vowels.contains(s.charAt(i))) {
                currentVowels++;
            }
        }
        maxVowels = currentVowels;

        // Slide the window
        for (int i = k; i < s.length(); i++) {
            // Add the next character in the window
            if (vowels.contains(s.charAt(i))) {
                currentVowels++;
            }
            // Remove the first character of the previous window
            // leetttcodeee
            if (vowels.contains(s.charAt(i - k))) {
                currentVowels--;
            }
            // Update the maximum vowels count
            maxVowels = Math.max(maxVowels, currentVowels);
        }

        return maxVowels;
    }



    public static void main(String[] args) {
        String s1 = "abciiidef";
        int k1 = 3;
        System.out.println("Output: " + maxVowels(s1, k1)); // Output: 3
    }


    ////////////// method 2 ///////////////
    public int maxVowels2(String s, int k) {
        int n = s.length();
        int max = 0, count = 0;

        // initial window
        for (int i = 0; i < k; i++) {
            if (isVowel(s.charAt(i))) count++;
        }
        max = count;

        // slide the window
        for (int i = k; i < n; i++) {
            if (isVowel(s.charAt(i))) count++;
            if (isVowel(s.charAt(i - k))) count--;
            max = Math.max(max, count);
        }
        return max;
    }

    private boolean isVowel(char c) {
        return "aeiou".indexOf(Character.toLowerCase(c)) >= 0;
    }

}
