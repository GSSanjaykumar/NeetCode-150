import java.util.*;
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int l = 1;
        int r = 0;
        
        for(int x : piles)
        {
            r = Math.max(r,x);
        }
        int ans = r;
        if(piles.length == h)
        {
            return r;
        }

        while(l<=r)
        {
            int mid = l + (r - l)/2;
            long hours = 0;
            for(int a : piles)
            {
              hours += (a - 1) / mid + 1;
            }

            if(hours<=h)
            {
                ans = mid;
                r=mid-1;
            }
            else
            {
                l = mid+1;
            }
            

        }
        return ans;
    }
}