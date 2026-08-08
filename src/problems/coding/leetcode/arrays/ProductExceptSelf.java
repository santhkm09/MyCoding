package problems.coding.leetcode.arrays;

class ProductExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int prefix = 1;
        // Step 1: Prefix product
        for (int i = 0; i < n; i++) {
            result[i] = prefix;
            prefix = prefix * nums[i];
        }
        // Step 2: Suffix product (from right side)
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] =result[i]* suffix;
            suffix = suffix * nums[i];
        }

        return result;
    }
}
