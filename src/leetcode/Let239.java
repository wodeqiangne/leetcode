package leetcode;

import java.util.*;

public class Let239 {

    public int[] maxSlidingWindow(int[] nums, int k) {

        int n = nums.length;

        Deque<Integer> deque = new LinkedList<>();
        for (int i = 0; i < k; i++) {
            while(!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);
        }

        int[] res = new int[n - k + 1];
        res[0] = nums[deque.peekFirst()];
        int index = 1;

        for (int i = k; i < n; i++) {
            while(!deque.isEmpty() && (i - deque.peekFirst()) >= k) {
                deque.pollFirst();
            }

            while(!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);

            res[index++] = nums[deque.peekFirst()];


        }
        return res;



    }
}
