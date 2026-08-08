package problems.coding.leetcode.arrays;

import java.util.HashSet;
import java.util.Set;

//Given an integer array nums, return true if any value appears more than once in the array, otherwise return false.
class ContainsDuplicate {

    public static boolean hasDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            if(!set.add(num)){
                return true;
            }
        }
        return false;
    }
    //Complexity
    //Time: O(n) average
    //Space: O(n)

}
