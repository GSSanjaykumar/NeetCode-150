class Solution {
    public int missingNumber(int[] nums) {
        int res = nums.length;

        for(int i = 0;i <= nums.length -1;i++)
        {
            res += i - nums[i];
        }

        return res;
        
    }
}