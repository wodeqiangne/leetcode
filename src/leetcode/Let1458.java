package leetcode;

public class Let1458 {

    public int maxDotProduct(int[] nums1, int[] nums2) {
        if (nums2.length < nums1.length) {
            return maxDotProductReal(nums2, nums1);
        }
        return maxDotProductReal(nums1, nums2);
    }

    public int maxDotProductReal(int[] nums1, int[] nums2) {
        int len1 = nums1.length;
        int len2 = nums2.length;
        // dp是长度为
        int[][] dp = new int[nums1.length][nums2.length];
        for (int i = 0; i < len1; i++) {
            for (int j = 0; j < len2; j++) {

                int current = nums1[i] * nums2[j];
                dp[i][j] = current;
                if (i > 0 && j > 0) {
                    dp[i][j] = Math.max(dp[i][j], dp[i - 1][j - 1] + current);
                }
                if (i > 0) {
                    dp[i][j] = Math.max(dp[i][j], dp[i - 1][j]);
                }
                if (j > 0) {
                    dp[i][j] = Math.max(dp[i][j], dp[i][j - 1]);
                }

            }
        }
        return dp[len1 - 1][len2 - 1];

    }
}
