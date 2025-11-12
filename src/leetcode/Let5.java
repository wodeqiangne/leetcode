package leetcode;

public class Let5 {
    public String longestPalindrome(String s) {
        int[][] mat = new int[s.length()][s.length()];
        String sub = "";
        for (int i = 0; i < s.length(); i++) {
            mat[i][i] = 1;
            sub = s.substring(i, i + 1);
        }
        for (int i = 1; i < s.length(); i++) {
            for (int j = 0; j + i < s.length(); j++) {
                if ( (i < 3 ||  mat[j + 1][j + i - 1] == 1) && s.charAt(j) == s.charAt(j + i)) {
                    mat[j][j + i] = 1;
                    if (i + 1 > sub.length()) {
                        sub = s.substring(j, j + i + 1);
                    }
                }
            }
        }
        return sub;

    }
}
