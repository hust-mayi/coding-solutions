class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        if (n <= 1) return 0;

        int jumps = 0;
        int currentEnd = 0; // 当前跳跃能到达的边界
        int farthest = 0;   // 当前能到达的最远位置

        for (int i = 0; i < n - 1; i++) {
            // 更新从当前位置能跳到的最远位置
            farthest = Math.max(farthest, i + nums[i]);

            // 到达当前跳跃的边界，需要再次跳跃
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;

                // 如果已经能到达最后位置，提前结束
                if (currentEnd >= n - 1) {
                    break;
                }
            }
        }

        return jumps;
    }
}