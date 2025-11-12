import leetcode.TreeNode;

public class Let105 {
    public int index = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        index = 0;
        return buildTree(preorder, inorder, 0, inorder.length - 1);

    }

    public TreeNode buildTree(int[] preorder, int[] inorder, int s, int end) {
        if (index >= preorder.length || s > end) {
            return null;
        }
        TreeNode t = new TreeNode(preorder[index]);

        int i = s;
        for (; i <= end; i++) {
            if (inorder[i] == preorder[index]) {
                break;
            }
        }
        this.index ++;

        t.left = buildTree(preorder, inorder, s, i - 1);
        t.right = buildTree(preorder, inorder, i + 1, end);
        return t;

    }

}
