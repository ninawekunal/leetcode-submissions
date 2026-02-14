class Solution {
    public int pivotIndex(int[] nums) {
        int[] prefixSumRight = new int[nums.length];

        int prefixSum = 0;
        for (int i = nums.length - 1; i >=0; i--) {
            prefixSum += nums[i];
            prefixSumRight[i] = prefixSum;
        }

        prefixSum = 0;
        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];
            if (prefixSumRight[i] - prefixSum == 0) return i;
        }
        return -1;
    }
}