package problems.coding.leetcode.frequencyOrHashing;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

//Pattern: Frequency Map + Min Heap
//A HashMap to count how many times each number appears.
//        A min-heap of size k to keep only the k most frequent numbers.
public class KthFrequencyElement {
        public int[] topKFrequent(int[] nums, int k) {
            Map<Integer, Integer> frequencyMap = new HashMap<>();

            for (int num : nums) {
                int currentFrequency =
                        frequencyMap.getOrDefault(num, 0);

                frequencyMap.put(num, currentFrequency + 1);
            }

            PriorityQueue<Integer> minHeap =
                    new PriorityQueue<>(
                            (a, b) -> Integer.compare(
                                    frequencyMap.get(a),
                                    frequencyMap.get(b)
                            )
                    );

            for (int number : frequencyMap.keySet()) {
                minHeap.offer(number);

                if (minHeap.size() > k) {
                    minHeap.poll();
                }
            }

            int[] result = new int[k];

            for (int i = 0; i < k; i++) {
                result[i] = minHeap.poll();
            }
            /*
            or you can just copy minHeap to int[]
            int[] result = minHeap.stream()
        .mapToInt(Integer::intValue)
        .toArray();
             */

            return result;
        }
    }

