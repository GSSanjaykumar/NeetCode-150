class Solution {
    public int maxProfit(int[] prices) {
        int minValue = Integer.MAX_VALUE;
        int maxProfit = 0;
        

        for(int i =0;i<prices.length;i++)
        {
            int profit = prices[i] - minValue;
            minValue = Math.min(minValue,prices[i]);
            maxProfit = Math.max(maxProfit,profit);

        }

        return maxProfit;
        
    }
}