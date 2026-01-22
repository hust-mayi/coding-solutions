class Solution {
    public int numSquares(int n) {
        int[] dp = new int[n + 1];

        // 初始化
        for (int i = 0; i <= n; i++) {
            dp[i] = i; // 最坏情况：全部用1，需要i个
        }

        // 动态规划
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j * j <= i; j++) {
                dp[i] = Math.min(dp[i], dp[i - j * j] + 1);
            }
        }

        return dp[n];
    }
}