package problems.coding.leetcode.arrays;
/*
Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements.
Note that you must do this in-place without making a copy of the array.
 */
public class MoveZeros {
    static void moveZeroes(int[] nums){
        int nonZero = 0; // Pointer to track the position for non-zero elements

        // Step 1: Move non-zero elements
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[nonZero] = nums[i];
                nonZero++;
            }
        }

        // Step 2: Fill the remaining positions with zeroes
        while (nonZero < nums.length) {
            nums[nonZero++] = 0;
        }
    }


    public static void main(String[] args) {
        int[] nums = {0,1,0,3,12,0};
        moveZeroes(nums);
        System.out.println("Output: " + java.util.Arrays.toString(nums));
    }
}
