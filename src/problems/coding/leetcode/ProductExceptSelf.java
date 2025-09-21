package problems.coding.leetcode;

import java.util.Arrays;

/*
Given an integer array nums, return an array answer such that answer[i] is equal to the product of all the elements of nums except nums[i].

The product of any prefix or suffix of nums is guaranteed to fit in a 32-bit integer.

You must write an algorithm that runs in O(n) time and without using the division operation
 */
public class ProductExceptSelf {
    static int[] product(int[] arr){
        int n = arr.length;
        int[] result = new int[n];
        // Step 1: Calculate the left product for each index
        result[0] = 1;
        for(int i=1; i< n; i++){
            result[i] = result[i-1] * arr[i-1];
        }
        // Step 2: Calculate the right product for each index and multiply with the result
        int right = 1; // No right product for the last element
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= right; // Multiply the current result with the right product
            right *= arr[i]; // Update the right product
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        int[] result = product(arr);
        System.out.println(Arrays.toString(result));
        for (int n: result){
            System.out.println(n);
        }
    }
}
