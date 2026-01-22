class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        // 步骤1：开始回溯
        backtrack(result, new StringBuilder(), 0, 0, n);
        return result;
    }

    private void backtrack(List<String> result, StringBuilder current,
                           int open, int close, int max) {
        // 步骤2：检查是否完成
        if (current.length() == max * 2) {
            result.add(current.toString());
            return;
        }

        // 步骤3：尝试添加左括号
        if (open < max) {
            current.append('(');                      // 选择
            backtrack(result, current, open + 1, close, max);  // 递归
            current.deleteCharAt(current.length() - 1);        // 撤销选择
        }

        // 步骤4：尝试添加右括号
        if (close < open) {
            current.append(')');                      // 选择
            backtrack(result, current, open, close + 1, max);  // 递归
            current.deleteCharAt(current.length() - 1);        // 撤销选择
        }
    }
}