class Solution {
    public int paths(int i, int j, int m, int n,int [][]dp) {
        if (i >= m || j >= n) {
            return 0;
        }
        if (i == m - 1 && j == n - 1) {
            return 1;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }

        int down = paths(i + 1, j, m, n,dp);
        int right = paths(i, j + 1, m, n,dp);

        dp[i][j] =down + right;
        return dp[i][j];
    }

    public int uniquePaths(int m, int n) {
        int [][] dp=new int[m][n];
        for(int[]row:dp){
            Arrays.fill(row,-1);
        }
        return paths(0, 0, m, n,dp);
    }
}