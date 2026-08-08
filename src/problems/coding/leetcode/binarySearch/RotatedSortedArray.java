package problems.coding.leetcode.binarySearch;

public class RotatedSortedArray {

    // Find minimum in a rotated sorted Array

        public int findMin(int[] nums) {

            int left = 0;
            int right = nums.length - 1;

            while (left < right) {

                int mid = left + (right - left) / 2;

                if (nums[mid] > nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            return nums[left];
        }
}
