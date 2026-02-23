class Solution {
    public boolean canJump(int[] nums) {
        int goalIndex = 0;
        boolean res = true;
        for (int i = nums.length - 1; i > 0; i--) {
            int maxJumpFromIndex = i + nums[i];
            if (maxJumpFromIndex >= goalIndex) {
                goalIndex = i;
            }
        }
        return nums[0] >= goalIndex ? true: false;
    }
}