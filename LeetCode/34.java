class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] result = new int[]{-1, -1};
        if (nums == null || nums.length == 0) return result;

        // 查找起始位置：找到第一个大于等于target的位置
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] >= target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        // 检查是否找到target
        if (left == nums.length || nums[left] != target) {
            return result;
        }
        result[0] = left;

        // 查找结束位置：找到第一个大于target的位置，然后减1
        left = 0;
        right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        result[1] = right; // 第一个大于target的位置减1
        return result;
    }
}