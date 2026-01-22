class Solution {
    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();

        // dp[i][j] 表示 word1 前 i 个字符转换成 word2 前 j 个字符的最少操作数
        int[][] dp = new int[m + 1][n + 1];

        // 初始化边界条件
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;  // word1 前 i 个字符变为空字符串，需要 i 次删除
        }
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;  // 空字符串变为 word2 前 j 个字符，需要 j 次插入
        }

        // 动态规划填表
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    // 字符相同，无需操作
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    // 字符不同，取三种操作的最小值
                    dp[i][j] = Math.min(
                            dp[i - 1][j - 1],  // 替换
                            Math.min(dp[i - 1][j],  // 删除
                                    dp[i][j - 1])  // 插入
                    ) + 1;
                }
            }
        }

        return dp[m][n];
    }
}