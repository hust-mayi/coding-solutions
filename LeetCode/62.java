class Solution {
    public int uniquePaths(int m, int n) {
        // dp[i][j] 表示到达 (i, j) 的路径数
        int[][] dp = new int[m][n];

        // 初始化第一列：每个位置只有一条路径（一直向下）
        for (int i = 0; i < m; i++) {
            dp[i][0] = 1;
        }

        // 初始化第一行：每个位置只有一条路径（一直向右）
        for (int j = 0; j < n; j++) {
            dp[0][j] = 1;
        }

        // 填充其他位置
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = dp[i-1][j] + dp[i][j-1];
            }
        }

        return dp[m-1][n-1];
    }
}