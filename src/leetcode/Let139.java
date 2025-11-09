package leetcode;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Let139 {

    public static class TreeNode {
        char v;
        List<TreeNode> children;

        public TreeNode(char v) {
            this.v = v;
        }

        public TreeNode(char v, List<TreeNode> children) {
            this.v = v;
            this.children = children;
        }
    }



    public boolean wordBreak2(String s, List<String> wordDict) {
        if (s.isEmpty()) {
            return true;
        }

        Set<String> set = new HashSet<>();
        for (String word : wordDict) {
            set.add(word);
        }
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;

        for (int i = 1; i < dp.length; i++) {
            for (int j = 0; j < i; j++) {
                String sub = s.substring(j, i);
                if (set.contains(sub) && dp[j]) {
                    dp[i] = true;
                }
            }
        }
        return dp[s.length()];
    }

}
