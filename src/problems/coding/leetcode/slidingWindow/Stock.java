package problems.coding.leetcode.slidingWindow;
/*
leetcode --121
You are given an array prices where prices[i] is the price of a given stock on the ith day.
You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock.
Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.
 */
public class Stock {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE; // track minimum price seen so far
        int maxProfit = 0;                // track maximum profit

        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;         // update min price
            } else {
                maxProfit = Math.max(maxProfit, price - minPrice);
            }
        }
        return maxProfit;
    }

}
