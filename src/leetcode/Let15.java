package leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Let15 {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            for (int j = i + 1; j < nums.length - 1; j++) {
                if (j != i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }

                int r = Arrays.binarySearch(nums, j + 1, nums.length, -nums[i] - nums[j]);
                if (r >= 0) {
                    List<Integer> list = new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[j]);
                    list.add(nums[r]);
                    result.add(list);
                }
            }
        }
        return result;
    }
}
