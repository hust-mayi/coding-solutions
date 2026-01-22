//方法1
class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;

        // 1. 将非正数和大于 n 的数替换为 n+1
        for (int i = 0; i < n; i++) {
            if (nums[i] <= 0 || nums[i] > n) {
                nums[i] = n + 1;
            }
        }

        // 2. 标记出现过的正整数：使用负数标记
        for (int i = 0; i < n; i++) {
            int num = Math.abs(nums[i]);
            if (num <= n) {
                int index = num - 1;
                // 将对应位置标记为负数（表示这个正整数出现过）
                if (nums[index] > 0) {  // 防止重复标记
                    nums[index] = -nums[index];
                }
            }
        }

        // 3. 找到第一个正数的位置
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                return i + 1;
            }
        }

        // 如果所有位置都是负数，说明 1 到 n 都出现了
        return n + 1;
    }
}