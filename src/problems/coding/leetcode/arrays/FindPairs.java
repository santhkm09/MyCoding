package problems.coding.leetcode.arrays;

import java.util.HashSet;
//  Find All Pairs in an Array that Sum to a Given Target
public class FindPairs {
    public static void main(String[] args) {
        int[] arr = {2, 4, 3, 5, 7, 8, 1};
        int target = 8;
        findPairs(arr, target);
    }

    public static void findPairs(int[] arr, int target) {
            HashSet<Integer> set = new HashSet<>();
            for(int num : arr){
                int compliment = target - num;
                if(set.contains(compliment)){
                    System.out.println(num + " " + compliment);
                }
                set.add(num);
            }

    }
}
