package leetcode;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Let437 {

    public int count = 0;
    public int pathSum(TreeNode root, int targetSum) {
        List<Long> list = new ArrayList<>();
        dfs(root, list, targetSum);
        return count;
    }

    public void dfs(TreeNode root, List<Long> target, int targetSum) {
        if (root == null) {
            return;
        }
        ListIterator<Long> iterator = target.listIterator();
        while (iterator.hasNext()) {
            long next = iterator.next();
            if (root.val + next == targetSum) {
                count++;
            }
            iterator.set(next + root.val);
        }
        if (root.val == targetSum) {
            count++;
        }
        target.add((long)root.val);
        dfs(root.left, target, targetSum);
        dfs(root.right, target, targetSum);
        target.remove(target.size() - 1);

        iterator = target.listIterator();
        while (iterator.hasNext()) {
            long next = iterator.next();
            iterator.set(next - root.val);
        }

    }




}
