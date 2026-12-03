
// Example 1:

// Input: prices = [7,1,5,3,6,4]
// Output: 5

// Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.
// Note that buying on day 2 and selling on day 1 is not allowed because you must buy before you sell.

// Example 2:

// Input: prices = [7,6,4,3,1]
// Output: 0
// Explanation: In this case, no transactions are done and the max profit = 0.

import java.util.ArrayDeque;
import java.util.Deque;

public class Leetcode_121 {

    public static int maxProfit(int[] prices) {

        int min = Integer.MAX_VALUE;
        int max = 0;

        for (int i = 0; i < prices.length; i++) {
            if (min > prices[i]) {
                min = prices[i];
            } else {
                max = Math.max(prices[i] - min, max);
            }
        }

        return max;
    }
    // public static int maxProfit(int[] prices) {

    //     Deque<Integer> stack = new ArrayDeque<>();
    //     int max = 0;

    //     for (int i = 0; i < prices.length; i++) {
    //         if (!stack.isEmpty()) {
    //             if (stack.peek() > prices[i]) {
    //                 stack.pop();
    //                 stack.push(prices[i]);
    //             } else {
    //                 max = Math.max(prices[i] - stack.peek(), max);
    //             }
    //         } else {
    //             stack.push(prices[i]);
    //         }
    //     }

    //     return max;
    // }

    public static void main(String[] args) {

        int[] prices = {7,8,1,5,3,6,4};
        //output : 5

        System.out.println(maxProfit(prices));
    }
}
