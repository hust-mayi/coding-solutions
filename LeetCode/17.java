import java.util.*;

class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return result;
        }

        // 建立数字到字母的映射
        String[] mapping = {
                "",    // 0
                "",    // 1
                "abc", // 2
                "def", // 3
                "ghi", // 4
                "jkl", // 5
                "mno", // 6
                "pqrs",// 7
                "tuv", // 8
                "wxyz" // 9
        };

        backtrack(digits, 0, new StringBuilder(), result, mapping);
        return result;
    }

    private void backtrack(String digits, int index, StringBuilder combination,
                           List<String> result, String[] mapping) {
        // 终止条件：组合长度等于数字串长度
        if (index == digits.length()) {
            result.add(combination.toString());
            return;
        }

        // 获取当前数字对应的字母
        int digit = digits.charAt(index) - '0';
        String letters = mapping[digit];

        // 遍历每个可能的字母
        for (int i = 0; i < letters.length(); i++) {
            // 选择当前字母
            combination.append(letters.charAt(i));

            // 递归处理下一个数字
            backtrack(digits, index + 1, combination, result, mapping);

            // 回溯：删除最后一个字母
            combination.deleteCharAt(combination.length() - 1);
        }
    }
}