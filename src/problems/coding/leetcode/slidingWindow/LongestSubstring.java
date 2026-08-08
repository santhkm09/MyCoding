package problems.coding.leetcode.slidingWindow;
import java.util.HashSet;

    public class LongestSubstring {
        public static void main(String[] args) {
            String input = "abcdefbcdbcabbadebcaa";
            System.out.println("Input: " + input);
            System.out.println("Longest Substring Without Repeating Characters: " + findLongestSubstring(input));
            System.out.println(input.substring(1,3));
        }
        public static String findLongestSubstring(String s) {
            int start = 0;  // Start of the sliding window
            int end = 0;    // End of the sliding window
            int maxLength = 0;  // Length of the longest substring
            int startIndex = 0; // Start index of the longest substring
            HashSet<Character> set = new HashSet<>(); // To track unique characters in the window

            while (end < s.length()) {
                char currentChar = s.charAt(end);

                // If character is not in the set, add it and expand the window
                if (!set.contains(currentChar)) {
                    set.add(currentChar);
                    end++;
                    // Update the maxLength and starting index of the longest substring
                    //end-start is windowlenght
                    if (end - start > maxLength) {
                        maxLength = end - start;
                        startIndex = start;
                    }
                } else {
                    // If character is already in the set, shrink the window from the start
                     set.remove(s.charAt(start));
                    start++;
                }
            }

            // Return the longest substring
            return s.substring(startIndex, startIndex + maxLength);
        }
    }

