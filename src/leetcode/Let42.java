package leetcode;

import java.util.Arrays;

public class Let42 {

    public int trap(int[] height) {
        int[] rightMax = new int[height.length];
        int[] leftMax = new int[height.length];

        int rM = -1;
        int lM = -1;
        for (int i = 0; i < height.length; i++) {
            lM = Math.max(lM, height[i]);
            leftMax[i] = lM;

            rM = Math.max(rM, height[height.length - 1 - i]);
            rightMax[height.length - 1 - i] = rM;
        }
        int sum = 0;
        for (int i = 0; i < height.length; i++) {
            if (rightMax[i] > height[i] && leftMax[i] > height[i]) {
                sum += Math.min(rightMax[i], leftMax[i]) - height[i];
            }
        }
        return sum;

    }

}
