package leetcode;

import java.util.*;


public class Let2099 {

    static class Pair implements Comparable<Pair> {
        int x;
        int index;

        @Override
        public int compareTo(Pair o) {
            return this.x - o.x;
        }
        public Pair(int index, int x) {
            this.index = index;
            this.x = x;
        }
    }


    public int[] maxSubsequence(int[] nums, int k) {
        Queue<Pair> queue = new PriorityQueue<>();

        for (int i = 0; i < nums.length; i++) {
            if (queue.size() < k) {
                queue.add(new Pair(i, nums[i]));
            } else {
                Pair p = queue.peek();
                if (p.x < nums[i]) {
                    p = queue.poll();
                    queue.add(new Pair(i, nums[i]));
                }
            }
        }

        Pair[] pairs = queue.toArray(new Pair[0]);
        int[] indices = new int[pairs.length];

        for (int i = 0; i < pairs.length; i++) {
            indices[i] = pairs[i].index;
        }
        Arrays.sort(indices);
        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            res[i] = nums[indices[i]];
        }


        return res;

    }
}
