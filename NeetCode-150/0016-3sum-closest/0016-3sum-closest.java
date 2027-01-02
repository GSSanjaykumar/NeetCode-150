class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int closestSum = nums[0] + nums[1] + nums[2];
        

        for(int i = 0;i<nums.length-2;i++)
        {
            int j = i +1;
            int k = nums.length-1;

            while(j<k)
            {
                int ans = nums[i]+nums[j]+nums[k];
                

                if(Math.abs(ans-target) < Math.abs(closestSum-target))
                {
                    closestSum = ans;
                }

                if(ans < target)
                {
                    j++;
                }
                else if(ans>target)
                {
                    k--;
                }
                else
                {
                    return ans;
                }

            }
        }

        return closestSum;
        
    }
}