import java.util.*;

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            // 创建当前行的列表
            List<Integer> row = new ArrayList<>();

            for (int j = 0; j <= i; j++) {
                // 每行的第一个和最后一个元素为1
                if (j == 0 || j == i) {
                    row.add(1);
                } else {
                    // 中间元素等于上一行的左上方和上方元素之和
                    List<Integer> prevRow = result.get(i - 1);
                    int left = prevRow.get(j - 1);
                    int right = prevRow.get(j);
                    row.add(left + right);
                }
            }

            result.add(row);
        }

        return result;
    }
}