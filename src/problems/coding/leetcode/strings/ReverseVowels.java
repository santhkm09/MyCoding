package problems.coding.leetcode.strings;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ReverseVowels {

    public static void main(String[] args) {
        String s1= "IceCream";
        String s2 = "Choclate";
        System.out.println("Output: " + reverseVowels(s1));
    }

    private static String reverseVowels(String s1) {
        Set<Character> vowels = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'));
        char[] chars = s1.toCharArray();
        int left=0, right = s1.length()-1;
        while (left<right){
            // Move left pointer until a vowel is found
            while (left<right && !vowels.contains(chars[left])){
                left++;
            }
            while (left< right && !vowels.contains(chars[right])){
                right--;
            }
            // Swap the vowels at the left and right pointers
            char temp = chars[left];
            chars[left]= chars[right];
            chars[right]= temp;
            // Move both pointers inward
            left++;
            right--;
        }
        return new String(chars);

    }
}
