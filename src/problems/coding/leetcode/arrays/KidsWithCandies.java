package problems.coding.leetcode.arrays;

import java.util.ArrayList;
import java.util.List;
/*
There are n kids with candies.
You are given an integer array candies,
where each candies[i] represents the number of candies the ith kid has,
 and an integer extraCandies, denoting the number of extra candies that you have.

Return a boolean array result of length n, where result[i] is true if,
after giving the ith kid all the extraCandies, they will have the greatest number of candies among all the kids, or false otherwise.

Note that multiple kids can have the greatest number of candies.
 */
public class KidsWithCandies {
     static List<Boolean> kidsWithCandies(int[] candies, int extraCandies){
        List<Boolean> result = new ArrayList<>();
        int maxCandies = 0;
         // Find the maximum number of candies any kid currently has
        for(int  candy : candies){
            maxCandies = Math.max(maxCandies, candy);
        }
         // Determine if each kid can have the greatest number of candies
        for (int candy : candies){
            if(candy + extraCandies >= maxCandies){
                result.add(true);
            }
            else {
                result.add(false);
            }
        }
        return result;
    }
    public static void main(String[] args) {
        int[] candies1 = {2, 3, 5, 1, 3};
        int extraCandies1 = 3;
        System.out.println(kidsWithCandies(candies1, extraCandies1)); // Output: [true, true, true, false, true]


        // Test Case 2
        int[] candies2 = {4, 2, 1, 1, 2};
        int extraCandies2 = 1;
        System.out.println(kidsWithCandies(candies2, extraCandies2)); // Output: [true, false, false, false, false]

    }
}
// TC O(n)
