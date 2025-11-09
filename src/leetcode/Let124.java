package leetcode;

public class Let124 {

    public int v = Integer.MIN_VALUE;

    public int maxPathSum1(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int leftMax = maxPathSum1(root.left);
        int rightMax = maxPathSum1(root.right);

        int left = Math.max(leftMax, 0);
        int right = Math.max(rightMax, 0);

        this.v = Math.max(v, root.val + left + right);

        return root.val + Math.max(left, right);

    }

    public int maxPathSum(TreeNode root) {
        int v1 = this.maxPathSum1(root);
        return Math.max(v1, this.v);

    }
}
