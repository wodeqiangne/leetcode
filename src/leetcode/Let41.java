package leetcode;

public class Let41 {

    public int firstMissingPositive(int[] nums) {
        int index = 0;
        while(index < nums.length) {
            if (nums[index] > 0 && nums[index] <= nums.length && nums[index] != index + 1) {
                int temp = nums[nums[index] - 1];
                nums[nums[index] - 1] = nums[index];

                if (temp > 0 && temp <= nums.length && temp != nums[index]) {
                    nums[index] = temp;
                } else {
                    nums[index] = 0;
                    index++;
                }
            } else {
                index++;
            }
        }
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }
        return nums.length + 1;
    }


}
