package problems.coding.leetcode.arrays;

import java.util.PriorityQueue;
// Given an array find the kth largest element
public class KthLargestElement {
    public static void main(String[] args) {
        int[] arr = {3, 2, 1, 5, 6, 4};
        int k = 3;
        System.out.println("Kth Largest Element: " + findKthLargest(arr, k));
    }

    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : nums) {
            minHeap.add(num);
            if (minHeap.size() > k) {
                minHeap.poll(); //Retrieves and removes the head of the queue (smallest element).
            }
        }
        return minHeap.peek(); //Retrieves the head of the queue (smallest element) without removing it.
    }
}
