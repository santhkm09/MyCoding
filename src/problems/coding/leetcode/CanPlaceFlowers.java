package problems.coding.leetcode;


/*
You have a long flowerbed in which some of the plots are planted, and some are not. However, flowers cannot be planted in adjacent plots.

Given an integer array flowerbed containing 0's and 1's, where 0 means empty and 1 means not empty, and an integer n,
return true if n new flowers can be planted in the flowerbed without violating the no-adjacent-flowers rule and false otherwise.
 */
public class CanPlaceFlowers {
    static boolean canPlaceFlowers(int[] flowerbed, int n) {
            int count = 0;
            for(int i= 0; i < flowerbed.length; i++){
                if (flowerbed[i] == 0
                        && (i == 0 || flowerbed[i - 1] == 0)
                        && (i == flowerbed.length - 1 || flowerbed[i + 1] == 0)) {
                    flowerbed[i] = 1; // Plant a flower here
                    count++; // Increment the count
                    // If we have planted enough flowers, return true
                    if (count >= n) {
                        return true;
                    }
                }
            }

        return count >= n; // Return whether we could plant enough flowers
    }


    public static void main(String[] args) {
        int[] flowerbed1 = {0, 1, 0,0, 0, 1,0};
        int n1 = 1;
        System.out.println(canPlaceFlowers(flowerbed1, n1));
    }
}
