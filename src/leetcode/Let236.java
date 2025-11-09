package leetcode;

import java.util.*;

public class Let236 {

    Map<Integer, TreeNode> map = new HashMap<>();

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        List<Integer> pList = traverse(root, p);
        List<Integer> qList = traverse(root, q);

        int last = 0;

        for (int i = 0; i < pList.size(); i++) {
            if (pList.size() - 1 - i >= 0 && qList.size() - 1 - i >= 0) {
                if (Objects.equals(pList.get(pList.size() - 1 - i), qList.get(qList.size() - 1 - i))) {
                    last = map.get(pList.get(pList.size() - 1 - i)).val;
                }
            }
        }

        return map.get(last);

    }

    public List<Integer> traverse(TreeNode root, TreeNode p) {
        if (root == null) {
            return null;
        }
        map.put(root.val, root);
        List<Integer> l = traverse(root.left, p);
        List<Integer> r =traverse(root.right, p);

        if (p.val == root.val) {
            List<Integer> temp = new ArrayList<>();
            temp.add(root.val);
            return temp;
        }
        if (l != null) {
            l.add(root.val);
            return l;
        }
        if (r != null) {
            r.add(root.val);
            return r;
        }
        return null;
    }

    TreeNode ans;

    public TreeNode lowestCommonAncestor1(TreeNode root, TreeNode p, TreeNode q) {
        dfs(root, p, q);
        return ans;
    }

    public boolean dfs(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) {
            return false;
        }

        boolean foundLeft = dfs(root.left, p, q);
        boolean foundRight = dfs(root.right, p, q);

        boolean p1 = root.val == p.val;
        boolean p2 = root.val == q.val;

        int count = 0;
        if (foundLeft) {
            count++;
        }
        if (foundRight) {
            count++;
        }
        if (p1) {
            count++;
        }
        if (p2) {
            count++;
        }

        if (count == 2) {
            ans = root;
            return true;
        }
        return foundLeft || foundRight || p1 || p2;
    }

}
