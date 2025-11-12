package leetcode;

import java.util.Arrays;

public class Let662 {

    public int widthOfBinaryTree(TreeNode root) {
        mat = new int[3001];
        Arrays.fill(mat, -300);
        build(root, 0);
        int max = 0;

        int start = 0; int end = 0;
        while(start <= mat.length) {
            int i = start;
            while(i <= end && i < mat.length  && mat[i] < -250) {
                i++;
            }
            int j = end;
            while(j >= mat.length || (j >= start  && mat[j] < -250)) {
                j--;

            }
                max = Math.max(max, j - i + 1);

            start = start * 2 + 1;
            end = end * 2 + 2;
        }
        return max;

    }
    int[] mat;
    public void build(TreeNode root, int index) {
        if (index >= mat.length) {
            return;
        }
        mat[index] = root.val;
        if (root.left != null) {
            build(root.left, index * 2 + 1);
        }
        if (root.right != null) {
            build(root.right, index * 2 + 2);
        }
        return;
    }
}
