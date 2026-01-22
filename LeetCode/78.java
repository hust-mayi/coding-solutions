import java.util.*;

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int start, List<Integer> path, List<List<Integer>> result) {
        // 每次递归都加入当前路径（所有路径都是子集）
        result.add(new ArrayList<>(path));

        // 从start开始，避免重复
        for (int i = start; i < nums.length; i++) {
            // 选择当前元素
            path.add(nums[i]);
            // 递归下一个元素
            backtrack(nums, i + 1, path, result);
            // 回溯，撤销选择
            path.remove(path.size() - 1);
        }
    }
}