public int maxSubArray(int[] nums) {
    int max = nums[0];
    int prev = nums[0];  // 相当于dp[i-1]

    for (int i = 1; i < nums.length; i++) {
        prev = Math.max(prev + nums[i], nums[i]);
        max = Math.max(prev, max);
    }

    return max;
}