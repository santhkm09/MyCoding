package problems.coding.leetcode.arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

// Find two numbers in an array that sum up to a target.
public class TwoSum {
    public static int[] twoSum(int[] sum, int target){
        Map<Integer, Integer> map = new HashMap<>();
        for (int i=0; i<sum.length; i++){
            int complement = target - sum[i];
            if(map.containsKey(complement)){
//                System.out.println("target "+ target);
//                System.out.println("index "+ i + " sum " + sum[i]);
//                System.out.println("complement " + complement);
//                System.out.println("compliment index "+map.get(complement));
//                System.out.println(map.get(complement)+" "+i);
                return new int[] {map.get(complement),i};
            }
            map.put(sum[i],i);
        }
        return null;
    }
    public static void main(String[] args) {
        int[] a = {8,3,1,2, 6, 11, 15};
        int target = 9;
        int[] sum = twoSum(a, target);

        // Print the result array
        if (sum.length > 0) {
            System.out.println("Indices: " + Arrays.toString(sum));
        } else {
            System.out.println("No two numbers sum up to the target.");
        }
    }


}
