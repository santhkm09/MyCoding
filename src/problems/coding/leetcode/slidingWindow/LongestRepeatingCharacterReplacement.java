package problems.coding.leetcode.slidingWindow;

public class LongestRepeatingCharacterReplacement {

    public static int characterReplacement(String s, int k) {

        int[] frequency = new int[26];

        int left = 0;
        int maxFrequency = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            char currentChar = s.charAt(right);

            // Increase the count of the current character
            frequency[currentChar - 'A']++;

            // Highest frequency of one character in the current window
            maxFrequency = Math.max(
                    maxFrequency,
                    frequency[currentChar - 'A']
            );

            // Current window needs too many replacements
            while ((right - left + 1) - maxFrequency > k) {

                char leftChar = s.charAt(left);

                frequency[leftChar - 'A']--;
                left++;
            }

            // Current window is valid
            maxLength = Math.max(
                    maxLength,
                    right - left + 1
            );
        }

        return maxLength;
    }

    public static void main(String[] args) {
        String s = "AABABBA";
        int k = 1;

        System.out.println(characterReplacement(s, k));
    }
}