package problems.coding.leetcode;

import java.util.*;
/*
You are given an integer array nums and an integer k.

In one operation, you can pick two numbers from the array whose sum equals k and remove them from the array.

Return the maximum number of operations you can perform on the array.
Example 2:

Input: nums = [3,1,3,4,3], k = 6
Output: 1
 */

public class MaxKSumPairs  {
    static int maxOperations(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int operations = 0;
        for(int num: nums){
            int complement = k- num;
            if(map.getOrDefault(complement, 0) > 0){
                operations++;
                map.put(complement, map.get(complement) - 1); // Reduce the count of the complement
            }
            else {
                // Add the current number to the map
                map.put(num, map.getOrDefault(num, 0) + 1);
            }

        }
       return operations;
    }
    public List<int[]> twoSumPairs(int[] nums, int target) {
        Set<Integer> seen = new HashSet<>();
        List<int[]> result = new ArrayList<>();

        for (int num : nums) {
            int complement = target - num;
            if (seen.contains(complement)) {
                result.add(new int[]{complement, num});
            }
            seen.add(num);
        }
        return result;
    }


    public static void main(String[] args) {
        int[] nums= {1,2,3,4};
        int k=5;
        System.out.println(maxOperations(nums,k));
    }
}
