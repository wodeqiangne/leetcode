package leetcode;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Let121 {

    public int maxProfit(int[] prices) {

        int sum = 0;
        for (int i = 0; i < prices.length; i++) {
            int maxLeft = maxProfit1(prices, 0, i);
            int maxRight = maxProfit1(prices, i, prices.length);

            sum = Math.max(sum, maxLeft + maxRight);
        }
        return sum;
    }

    public int maxProfit1(int[] prices, int start, int end) {
        if (start == end || start + 1 == end) {
            return 0;
        }
        int min = prices[start];
        int max = 0;
        for (int i = start + 1; i < end; i++) {
            if (prices[i] < min) {
                min = prices[i];
            } else {
                max = Math.max(max, prices[i] - min);
            }
        }
        return max;
    }

}


