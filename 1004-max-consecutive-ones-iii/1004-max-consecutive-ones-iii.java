class Solution {
    public int longestOnes(int[] nums, int k) {
        
        // we can use a sliding window which keeps track of the zeroCount for that window.
        // Which tells us, that if zeroCount <= k, we can flip those many zeros to 1

        int left = 0;
        int zeroCount = 0;
        int longestWindow = 0;
        for (int right = 0; right < nums.length; right++) {
            int num = nums[right];
            if (nums[right] == 0) zeroCount++;
            while (zeroCount > k) {
                if (nums[left] == 0) zeroCount--;
                left++;
            }
            longestWindow = Math.max(longestWindow, right - left + 1);
        }
        return longestWindow;
    }
}