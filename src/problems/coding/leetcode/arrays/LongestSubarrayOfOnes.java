package problems.coding.leetcode.arrays;

public class LongestSubarrayOfOnes {
    public int longestSubarray(int[] nums) {
        int maxLength = 0;
        int count = 0;

       for(int num: nums){
           if(num==1){
               count++;
              maxLength= Math.max(maxLength, count);
           }
           else {
               count=0;
           }
       }

        return maxLength;
    }

    public static void main(String[] args) {
        LongestSubarrayOfOnes solution = new LongestSubarrayOfOnes();

        // Example 1
        int[] nums1 = {1, 1, 0, 1};
        System.out.println("Output: " + solution.longestSubarray(nums1)); // Output: 3

        // Example 2
        int[] nums2 = {0, 1, 1, 1, 0, 1, 1, 0, 1};
        System.out.println("Output: " + solution.longestSubarray(nums2)); // Output: 5

        // Example 3
        int[] nums3 = {1, 1, 1};
        System.out.println("Output: " + solution.longestSubarray(nums3)); // Output: 2
    }
}
