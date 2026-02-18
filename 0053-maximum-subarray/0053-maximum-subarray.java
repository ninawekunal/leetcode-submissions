class Solution {
    public int maxSubArray(int[] nums) {
        // Since sliding window doesn't work on negatives, because we increase the window if cumulativeSum <= targetSum.
        // Negatives will just throw that out of the window.

        // What's the best subArray ending at index i? 
        int bestSumAtIndex = 0;
        int cumSum = 0;
        int globalMax = Integer.MIN_VALUE;

        // [-2,1,-3,4,-1,2,1,-5,4]
        for (int num: nums) {
            cumSum = bestSumAtIndex + num;
            bestSumAtIndex = Math.max(num, cumSum);
            globalMax = Math.max(bestSumAtIndex, globalMax);
        }
        return globalMax;
    }
}