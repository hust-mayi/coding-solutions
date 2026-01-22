class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // 保证 nums1 是较短的数组，简化处理
        if (nums1.length > nums2.length) {
            int[] temp = nums1;
            nums1 = nums2;
            nums2 = temp;
        }

        int m = nums1.length;
        int n = nums2.length;
        int totalLeft = (m + n + 1) / 2; // 左边应该有多少个元素

        // 在 nums1 的区间 [0, m] 中寻找合适的分割线 i
        int left = 0;
        int right = m;

        while (left < right) {
            int i = left + (right - left + 1) / 2; // nums1 的分割线（左边元素个数）
            int j = totalLeft - i; // nums2 的分割线（左边元素个数）

            // 检查 nums1[i-1] 是否 <= nums2[j]
            if (nums1[i - 1] > nums2[j]) {
                // 分割线需要左移
                right = i - 1;
            } else {
                // 分割线需要右移或保持
                left = i;
            }
        }

        int i = left; // nums1 的分割线
        int j = totalLeft - i; // nums2 的分割线

        // 计算四个关键值
        int nums1LeftMax = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
        int nums1RightMin = (i == m) ? Integer.MAX_VALUE : nums1[i];
        int nums2LeftMax = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
        int nums2RightMin = (j == n) ? Integer.MAX_VALUE : nums2[j];

        if ((m + n) % 2 == 1) {
            // 总数为奇数，中位数是左边最大值
            return Math.max(nums1LeftMax, nums2LeftMax);
        } else {
            // 总数为偶数，中位数是左边最大值和右边最小值的平均值
            return (Math.max(nums1LeftMax, nums2LeftMax) + Math.min(nums1RightMin, nums2RightMin)) / 2.0;
        }
    }
}