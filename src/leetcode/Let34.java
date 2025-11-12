package leetcode;

public class Let34 {
    public int[] searchRange(int[] nums, int target) {
        if (nums.length == 0) {
            return new int[]{-1,-1};
        }

        int start = 0, end = nums.length - 1;

        while (start < end) {
            int mid = (start + end + 1) / 2;
            if (nums[mid] < target) {
                start = mid + 1;
            } else if (nums[mid] > target || (mid > 0 && nums[mid - 1] == target)) {
                end = mid - 1;
            } else {
                start = mid;
                end = mid;
            }
        }
        if (start >= nums.length || nums[start] != target) {
            return new int[]{-1,-1};
        }
        int r1 = start;


        start = 0;
        end = nums.length - 1;

        while (start < end) {
            int mid = (start + end + 1) / 2;
            if (nums[mid] < target || (mid + 1 <= nums.length - 1 && nums[mid + 1] == target)) {
                start = mid + 1;
            } else if (nums[mid] > target) {
                end = mid - 1;
            }else {
                start = mid;
                end = mid;
            }
        }
        int r2 = start;
        return new int[]{r1, r2};
    }
}
