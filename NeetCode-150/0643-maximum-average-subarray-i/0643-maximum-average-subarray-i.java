class Solution {
    public double findMaxAverage(int[] nums, int k) {

        double windowSum = 0;
        double maxSum = Double.NEGATIVE_INFINITY;
        int left = 0;

        for (int right = 0; right < nums.length; right++) {

            windowSum += nums[right];

            if (right - left + 1 > k) {
                windowSum -= nums[left];
                left++;
            }

            if (right - left + 1 == k) {
                maxSum = Math.max(maxSum, windowSum);
            }
        }

        return maxSum / k;
    }
}