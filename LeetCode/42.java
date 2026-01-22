public class Solution {
    public int trap(int[] height) {
        if (height == null || height.length == 0) {
            return 0;
        }

        int left = 0, right = height.length - 1; // 初始化左右指针
        int maxLeft = 0, maxRight = 0; // 初始化左右两侧的最大高度
        int water = 0; // 初始化接雨水的总量

        while (left < right) {
            if (height[left] <= height[right]) {
                // 如果左边的柱子矮，那么左边的柱子能接的雨水量由它自己决定，但实际能接的雨水量受限于maxLeft
                water += Math.max(0, maxLeft - height[left]);
                maxLeft = Math.max(maxLeft, height[left]); // 更新左侧最大高度
                left++; // 左指针向右移动
            } else {
                // 同理，如果右边的柱子矮，更新右侧最大高度并向左移动指针
                water += Math.max(0, maxRight - height[right]);
                maxRight = Math.max(maxRight, height[right]);
                right--;
            }
        }

        return water;
    }
}