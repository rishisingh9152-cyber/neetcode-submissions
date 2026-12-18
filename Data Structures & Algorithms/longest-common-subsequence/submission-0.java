

class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();
        int[][] memo = new int[m][n];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        return dfs(text1, text2, 0, 0, memo);
    }

    private int dfs(String text1, String text2, int i, int j, int[][] memo) {
        if (i == text1.length() || j == text2.length()) {
            return 0;
        }
        if (memo[i][j] != -1) {
            return memo[i][j];
        }

        int ans;
        if (text1.charAt(i) == text2.charAt(j)) {
            ans = 1 + dfs(text1, text2, i + 1, j + 1, memo);
        } else {
            ans = Math.max(
                dfs(text1, text2, i + 1, j, memo),
                dfs(text1, text2, i, j + 1, memo)
            );
        }

        memo[i][j] = ans;
        return ans;
    }
}