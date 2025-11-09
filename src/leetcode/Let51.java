package leetcode;

import java.util.ArrayList;
import java.util.List;

public class Let51 {
    private List<List<String>> res = new ArrayList<>();
    public List<List<String>> solveNQueens(int n) {
        res = new ArrayList<>(); // 重新初始化结果列表
        int[][] mat = new int[n][n];
        for (int j = 0; j < n; j++) {
            mat[j] = new int[n];
        }
        dfs(mat, 0, n);
        return res;
    }
    public void dfs(int[][] mat, int i, int n) {
        if (i == n) {
            res.add(generate(mat));
            return;
        }
        for (int j = 0; j < n; j++) {
            if (check(mat, i, j, n)) {
                mat[i][j] = 1;
                dfs(mat, i + 1, n);
                mat[i][j] = 0;
            }
        }
    }

    private List<String> generate(int[][] mat) {
        List<String> list = new ArrayList<>();
        for (int i = 0; i < mat.length; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < mat[0].length; j++) {
                if (mat[i][j] == 1) {
                    sb.append("Q");
                } else {
                    sb.append(".");
                }
            }
            list.add(sb.toString());
        }
        return list;
    }

    public boolean check(int[][] mat, int i, int j, int n) {
        for (int k = 0; k < i; k++) {
            if (mat[k][j] == 1) {
                return false;
            }
        }
        for (int k = 0; k < j; k++) {
            if (mat[i][k] == 1) {
                return false;
            }
        }
        for (int k = 1; k <= i; k++) {
            if (i - k >= 0 && j - k >= 0 && mat[i - k][j - k] == 1) {
                return false;
            }
            if (i - k >= 0 && j + k < n && mat[i - k][j + k] == 1) {
                return false;
            }
        }
        return true;
    }
}
