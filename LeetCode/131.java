import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        if (s == null || s.length() == 0) {
            return result;
        }

        int n = s.length();

        // 步骤1：动态规划预处理回文表
        boolean[][] dp = new boolean[n][n];

        // 初始化：单个字符都是回文
        for (int i = 0; i < n; i++) {
            dp[i][i] = true;
        }

        // 计算所有子串是否为回文
        for (int len = 2; len <= n; len++) {  // 子串长度
            for (int i = 0; i <= n - len; i++) {  // 起始位置
                int j = i + len - 1;  // 结束位置

                if (len == 2) {
                    dp[i][j] = (s.charAt(i) == s.charAt(j));
                } else {
                    dp[i][j] = (s.charAt(i) == s.charAt(j)) && dp[i + 1][j - 1];
                }
            }
        }

        // 步骤2：回溯搜索所有分割方案
        List<String> current = new ArrayList<>();
        backtrack(s, 0, dp, current, result);

        return result;
    }

    private void backtrack(String s, int start, boolean[][] dp,
                           List<String> current, List<List<String>> result) {
        // 终止条件：已处理完整个字符串
        if (start == s.length()) {
            result.add(new ArrayList<>(current));
            return;
        }

        // 尝试所有可能的分割点
        for (int end = start; end < s.length(); end++) {
            // 如果 s[start...end] 是回文串
            if (dp[start][end]) {
                // 将当前回文子串加入路径
                current.add(s.substring(start, end + 1));

                // 递归处理剩余部分
                backtrack(s, end + 1, dp, current, result);

                // 回溯：移除最后一个子串
                current.remove(current.size() - 1);
            }
        }
    }
}