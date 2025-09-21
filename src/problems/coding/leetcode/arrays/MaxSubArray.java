package problems.coding.leetcode.arrays;

class MaxSubArray {
    public int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            // Either start fresh at nums[i], or extend previous sum
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }
    //nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
    //[4, -1, 2, 1] → sum = 6
}
