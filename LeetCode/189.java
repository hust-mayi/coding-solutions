// 3种方法
// 方法1：反转法
class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n; // 处理 k 大于数组长度的情况
        if (k == 0) return; // 如果 k=0 或 n=0，无需旋转

        // 三步反转
        reverse(nums, 0, n - 1); // 1. 整体反转
        reverse(nums, 0, k - 1); // 2. 反转前 k 个
        reverse(nums, k, n - 1); // 3. 反转剩余部分
    }

    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}