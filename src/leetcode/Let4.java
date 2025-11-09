package leetcode;

public class Let4 {

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length < nums2.length) {
            return findMedianSortedArrays1(nums1, nums2);
        } else {
            return findMedianSortedArrays1(nums2, nums1);
        }
    }

    public double findMedianSortedArrays1(int[] nums1, int[] nums2) {
        int i = 0;
        int totalLength = nums1.length + nums2.length + 1;
        int j = totalLength / 2 - i;

        int start = 0; int end = nums1.length;

        while (true) {
            i = start + (end - start) / 2;
            j = totalLength / 2 - i;

            if (i <= nums1.length - 1 && j >= 1 && nums1[i] < nums2[j - 1]) {
                start = i + 1;
            } else if (j <= nums2.length - 1 && i >= 1 && nums2[j] < nums1[i - 1]) {
                end = i - 1;
            } else {
                break;
            }
        }

        if ((nums1.length + nums2.length) % 2 == 0) {

            int left = Integer.MAX_VALUE;
            if (i <= nums1.length - 1) {
                left = nums1[i];
            }

            if (j <= nums2.length - 1) {
                left = Math.min(left, nums2[j]);
            }

            int right = Integer.MIN_VALUE;
            if (i - 1  >= 0) {
                right = nums1[i - 1];
            }

            if (j - 1  >= 0) {
                right = Math.max(right, nums2[j - 1]);
            }

            return (double)(left + right) / 2;
        } else {
            int small = Integer.MIN_VALUE;
            if (i - 1 <= nums1.length - 1 && i - 1 >= 0) {
                small = nums1[i - 1];
            }
            small = Math.max(small, nums2[j - 1]);
            return (double)small;
        }

    }
}
