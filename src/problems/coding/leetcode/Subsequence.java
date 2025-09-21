package problems.coding.leetcode;
/*
Given two strings s and t, return true if s is a subsequence of t, or false otherwise.

A subsequence of a string is a new string that is formed from the original string by deleting some (can be none) of the characters without disturbing the relative positions of the remaining characters. (i.e., "ace" is a subsequence of "abcde" while "aec" is not).


 */
public class Subsequence {
    static boolean isSubsequence(String s, String t) {
        int i = 0, j = 0;
        // Traverse both strings
        while (i < s.length() && j < t.length()) {
            // If characters match, move both pointers
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
            // Move the pointer in t

        }

        // If we have traversed the entire s, it's a subsequence
        return i == s.length();
    }

    public static void main(String[] args) {
        String s = "abc";
        String t = "ahcgdb";
        System.out.println(isSubsequence(s,t));
    }
}
