class Solution {
    public int subarraySum(int[] nums, int k) {
        // 哈希表：前缀和 -> 出现次数
        Map<Integer, Integer> prefixSumCount = new HashMap<>();
        // 初始化，前缀和为0出现1次（表示空数组）
        prefixSumCount.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int num : nums) {
            // 计算当前前缀和
            sum += num;
            // 需要找到的前缀和：sum - target = k  -> target = sum - k
            int target = sum - k;
            // 如果存在这样的前缀和，则累加次数
            if (prefixSumCount.containsKey(target)) {
                count += prefixSumCount.get(target);
            }
            // 将当前前缀和加入哈希表
            prefixSumCount.put(sum, prefixSumCount.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}