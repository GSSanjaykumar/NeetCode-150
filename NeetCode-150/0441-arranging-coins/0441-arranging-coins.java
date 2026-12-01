class Solution {
    public int arrangeCoins(int n) {

        int left = 0;
        int right = n;
        int ans = 0;
        if(n==1)
        {
            return 1;
        }

        while (left <= right) {

            int k = left + (right - left) / 2;

            long coinsRequired = (long) k * (k + 1) / 2;

            if (coinsRequired <= n) {

                ans = k;
                left = k+1;
            } else {

                right = k-1;

            }
        }

        return ans;
    }
}