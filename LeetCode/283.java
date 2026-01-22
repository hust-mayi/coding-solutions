class Solution {
    public void moveZeroes(int[] nums) {
        int nonzeroindex = 0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]!=0)
            {
                int temp = nums[nonzeroindex];
                nums[nonzeroindex++]=nums[i];
                nums[i]=temp;
            }
        }
    }
}