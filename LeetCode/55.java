class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        int maxReach = 0; // 当前能到达的最远位置

        for (int i = 0; i < n; i++) {
            if (i > maxReach) {
                return false; // 无法到达当前位置
            }
            maxReach = Math.max(maxReach, i + nums[i]);

            if (maxReach >= n - 1) {
                return true; // 已经可以到达最后位置
            }
        }

        return maxReach >= n - 1;
    }
}