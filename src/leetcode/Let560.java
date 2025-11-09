package leetcode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Let560 {

    public int subarraySum(int[] nums, int k) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int[] sum = new int[nums.length + 1];
        for (int i = 1; i <= nums.length; i++) {
            sum[i] = sum[i - 1] + nums[i - 1];
        }
        Map<Integer, Integer> m = new HashMap<>();

        m.put(0, 1);
        int count = 0;

        for (int i = 1; i < sum.length; i++) {
            if (m.containsKey(sum[i] - k)) {
                count += m.get(sum[i] - k);
            }

            int r = m.getOrDefault(sum[i], 0);
            m.put(sum[i], r + 1);
        }
        return count;
    }
}
