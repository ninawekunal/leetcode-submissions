class Solution {
    public int maximumProduct(int[] nums) {
        // greedy
        Arrays.sort(nums);
        int n = nums.length;
        int checkLargest = nums[n-1] * nums[n-2] * nums[n-3];
        int checkSmallest = nums[n-1] * nums[1] * nums[0];
        return Math.max(checkLargest, checkSmallest);
    }
}