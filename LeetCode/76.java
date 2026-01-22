import java.util.HashMap;
import java.util.Map;

class Solution {
    public String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }

        // 记录 t 中字符需要的数量
        Map<Character, Integer> need = new HashMap<>();
        for (char c : t.toCharArray()) {
            need.put(c, need.getOrDefault(c, 0) + 1);
        }

        // 滑动窗口
        Map<Character, Integer> window = new HashMap<>();
        int left = 0, right = 0;
        int valid = 0; // 窗口中满足 need 条件的字符种类数

        // 记录最小覆盖子串的起始位置和长度
        int start = 0, minLen = Integer.MAX_VALUE;

        while (right < s.length()) {
            // 扩大窗口
            char c = s.charAt(right);
            right++;

            // 更新窗口数据
            if (need.containsKey(c)) {
                window.put(c, window.getOrDefault(c, 0) + 1);
                // 如果窗口中该字符的数量等于需要数量，则 valid++
                if (window.get(c).equals(need.get(c))) {
                    valid++;
                }
            }

            // 当窗口包含 t 的所有字符时，尝试收缩窗口
            while (valid == need.size()) {
                // 更新最小覆盖子串
                if (right - left < minLen) {
                    start = left;
                    minLen = right - left;
                }

                // 收缩窗口
                char d = s.charAt(left);
                left++;

                if (need.containsKey(d)) {
                    // 如果移出前窗口中的数量等于需要数量，移出后就不再满足
                    if (window.get(d).equals(need.get(d))) {
                        valid--;
                    }
                    window.put(d, window.get(d) - 1);
                }
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
    }
}