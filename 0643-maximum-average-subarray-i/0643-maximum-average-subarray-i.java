class Solution {
    public double findMaxAverage(int[] nums, int k) {
        // Classic sliding window pattern
        // Keep adding elements to the window as long as the total elements <= k
        // When we see total size == k, calculate avg, update globalMaxAvg, and move on
        // When window size exceeds k, shrink window from left.

        int left = 0;
        double maxAverage = Double.NEGATIVE_INFINITY;
        double runningSum = 0;
        for (int right = 0; right < nums.length; right++) {
            int num = nums[right];
            runningSum += num;

            while ((right - left + 1) > k) {
                runningSum -= nums[left++];
            }
            // at this point heap size <=k
            if ((right - left + 1) == k) {
                double average = runningSum/k;
                maxAverage = Math.max(maxAverage, average);
            }
        }
        return maxAverage;
    }
}