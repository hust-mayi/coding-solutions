class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        // 如果数组没有旋转（已经是升序），直接返回第一个元素
        if (nums[left] < nums[right]) {
            return nums[left];
        }

        // 二分查找最小值
        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] < nums[right]) {
                // 中间元素小于右边界，说明最小值在左半部分（包括mid）
                right = mid;
            } else {
                // 中间元素大于右边界，说明最小值在右半部分（不包括mid）
                left = mid + 1;
            }
        }

        return nums[left];
    }
}