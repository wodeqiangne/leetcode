package leetcode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Let128 {
    public int longestConsecutive(int[] nums) {

        for (int num : nums) {
            m.put(num, num);
        }

        for (int num : nums) {
            if (m.containsKey(num - 1)) {
                union(num, num - 1);
            }
        }
        int max = 1;
        for (int num : nums) {
            int f = find(num);
            if (f > num) {
                max = Math.max(max, f - num + 1);
            } else {
                max = Math.max(max, num - f  + 1);
            }
        }
        return max;



    }

    Map<Integer, Integer> m = new HashMap<>();

    public int find(int a) {
        int f = m.get(a);
        if (f != a) {
            int v = find(f);
            m.put(a, v);
            return v;
        }
        return f;
    }

    public void union(int a, int b) {
        int f = m.get(a);
        int g = m.get(b);

        if (f != g) {
            m.put(f, g);
        }
    }




}
