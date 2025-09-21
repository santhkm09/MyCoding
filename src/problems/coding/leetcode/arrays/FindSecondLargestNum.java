package problems.coding.leetcode.arrays;
// interview question -- Collebera(Amazon)
class FindSecondLargestNumber{
    public static void main(String[] args) {
        int[] arr = {12, 33, 1, 10, 34, 1};
        int second = findSecondLargeNumber(arr);
        System.out.println("Second Large Element is : "+second);

    }

    public static int findSecondLargeNumber(int[] arr) {
        if (arr.length < 2) {
            throw new IllegalArgumentException("Array mist contain at least two distinct elements.");
        }

        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && num != first) {
                second = num;
            }
        }


        if (second == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("No second largest element found.");
        }
        return second;
    }
}
// Time Complexity: Note: O(n) (Linear time), since we traverse the array only once.


