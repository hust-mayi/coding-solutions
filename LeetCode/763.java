import java.util.*;

class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> result = new ArrayList<>();
        if (s == null || s.length() == 0) {
            return result;
        }

        // 1. 记录每个字符最后出现的位置
        int[] last = new int[26]; // 只有小写字母
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            last[c - 'a'] = i;
        }

        // 2. 划分片段
        int start = 0; // 当前片段的起始位置
        int end = 0;   // 当前片段的结束位置

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            // 更新当前片段的结束位置
            end = Math.max(end, last[c - 'a']);

            // 如果当前位置等于结束位置，说明找到了一个片段
            if (i == end) {
                result.add(end - start + 1);
                start = end + 1; // 下一个片段的开始
            }
        }

        return result;
    }
}