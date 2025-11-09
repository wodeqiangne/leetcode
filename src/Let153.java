public class Let153 {
    public int findMin(int[] nums) {
        int start = 0, end = nums.length - 1;
        while (start < end) {
            int mid = (end + start + 1) / 2;
            if (nums[start] < nums[mid]) {
                if (nums[start] < nums[end]) {
                    return nums[start];
                }
                start = mid + 1;
            } else {
                if (mid > 0 && nums[mid] < nums[mid - 1]) {
                    return nums[mid];
                }
                end = mid;
            }
        }
        return nums[end];
    }
}
