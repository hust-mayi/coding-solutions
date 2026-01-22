import java.util.*;

class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        // 将字典转换为 HashSet 以便快速查找
        Set<String> wordSet = new HashSet<>(wordDict);
        int n = s.length();

        // dp[i] 表示 s 的前 i 个字符是否可以被拆分
        boolean[] dp = new boolean[n + 1];
        dp[0] = true; // 空字符串可以被拆分

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                // 如果前 j 个字符可以被拆分，且子串 s[j:i] 在字典中
                if (dp[j] && wordSet.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break; // 找到一种拆分方式即可
                }
            }
        }

        return dp[n];
    }
}