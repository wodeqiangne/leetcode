package leetcode;

import java.util.*;

public class small632 {
    public int[] smallestRange(List<List<Integer>> nums) {
        Queue<Integer> queue = new PriorityQueue<>();

        Map<Integer, List<Integer>> mm = new HashMap<>();
        int max = -1000000;
        int[] index = new int[nums.size()];
        for (int i = 0; i < nums.size(); i++) {
            queue.add(nums.get(i).getFirst());
            if (mm.containsKey(nums.get(i).getFirst())) {
                mm.get(nums.get(i).getFirst()).add(i);
            } else {
                List<Integer> list = new ArrayList<>();
                list.add(i);
                mm.put(nums.get(i).getFirst(), list);
            }
            max = Math.max(max, nums.get(i).getFirst());
        }

        int a = -1000000;
        int b = 10000000;
        boolean flag = false;
        while (!flag) {
            int smallest = queue.poll();

            List<Integer> indexResult = mm.get(smallest);
            mm.remove(smallest);
            for (Integer i : indexResult) {
                index[i]++;
                if (index[i] >= nums.get(i).size()) {
                    flag = true;
                } else {
                    queue.add(nums.get(i).get(index[i]));
                    max = Math.max(max, nums.get(i).get(index[i]));

                    if (mm.containsKey(nums.get(i).getFirst())) {
                        mm.get(nums.get(i).getFirst()).add(i);
                    } else {
                        List<Integer> list = new ArrayList<>();
                        list.add(i);
                        mm.put(nums.get(i).getFirst(), list);
                    }
                }
            }


            if (b - a > max - smallest || (b - a == max - smallest) && smallest < a) {
                b = max;
                a = smallest;
            }
        }
        return new int[]{a, b};
    }
}
