class Solution {
    public int lengthOfLIS(int[] nums) {
        if(nums.length <= 1){
            return nums.length;
        }
        
        // Time: O(n^2)
        // Space: O(n)
        // nums = [10, 9, 2, 5, 3, 7, 101, 18]
        // dp[] = [1, 1, 1, 1, 1, 1, 1, 1]
        // max = -x
        
        int[] dp = new int[nums.length];
        Arrays.fill(dp, 1);
        int max = -1;
        for(int i = 1;i<nums.length;i++){
            for(int j=0;j<i;j++){
                if(nums[j] < nums[i]){
                    dp[i] = Math.max(dp[j] + 1, dp[i]);
                }
            }
            max = Math.max(dp[i], max);
        }
        return max;
    }
}