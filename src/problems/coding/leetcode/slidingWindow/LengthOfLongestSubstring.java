package problems.coding.leetcode.slidingWindow;


import java.util.HashSet;
import java.util.Set;

public class LengthOfLongestSubstring {
    public int lengthOfLongestSubstring(String s) {

        Set<Character> set = new HashSet<>();

        int left = 0;
        int max = 0;

        for (int right = 0; right < s.length(); right++) { // a,a,a,b,b,c,c,c

            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(s.charAt(right));
            /* currentLength= right- left +1
                    if (currentLength > maxLength) {
            maxLength = currentLength;
            startIndex = left;
        }
    }

    return s.substring(startIndex, startIndex + maxLength);
}
             */
            max = Math.max(max, right - left + 1); // Length = End - start +1
        }

        return max;
    }
}