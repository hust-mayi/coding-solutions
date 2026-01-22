class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int maxlen = 0;
        for (int num : set) {
            if (set.contains(num - 1)){
                continue;
            }
            int currnum = num;
            int currlen = 1;
            while(set.contains(currnum+1)){
                currnum += 1;
                currlen += 1;
            }
            maxlen = Math.max(maxlen,currlen);
        }
        return maxlen;
    }
}