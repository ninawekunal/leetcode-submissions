class Solution {
    public int rob(int[] nums) {
        int prev1 = 0; // dp[i-1]
        int prev2 = 0; // dp[i-2]

        for (int house: nums) {
            int rob = house + prev2;
            int skip = prev1;
            int profitAtChoice = Math.max(rob, skip);

            prev2 = prev1;
            prev1 = profitAtChoice;
        }
        return prev1;
    }
}