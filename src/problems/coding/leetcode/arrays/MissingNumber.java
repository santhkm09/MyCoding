package problems.coding.leetcode.arrays;

//Given an array of size 𝑛−1 containing integers from 1 to n with one number missing,
// find the missing number.
public class MissingNumber {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 6};
        int n = 6; // Range is 1 to 6
        System.out.println("Missing number is: " + findMissingNumber(arr, n));
    }

    public static int findMissingNumber(int[] arr, int n) {
        int totalSum = n * (n + 1) / 2;
        int arraySum = 0;
        for (int num : arr) {
            arraySum = num+ arraySum;
        }
        return totalSum - arraySum;
    }
}
