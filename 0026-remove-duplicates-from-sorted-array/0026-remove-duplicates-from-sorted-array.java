class Solution {
    public int removeDuplicates(int[] nums) {
        int index = 0;

        for (int i = 0; i < nums.length; i++) {
            while (i + 1 < nums.length && nums[i] == nums[i + 1]) {
                i++;
                continue;
            }
            nums[index++] = nums[i];
        }
        return index;
    }
}