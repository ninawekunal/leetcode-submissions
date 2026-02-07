class Solution {
    public int searchInsert(int[] nums, int target) {
        // We'll use binary search invariant 2 - to use half-open interval.
        // i.e. We want to return an index present between [0, nums.length) -> answer exists in this range for sure
        int start = 0;
        int end = nums.length;
        while (start < end) {
            int mid = start + (end - start)/2;
            if (nums[mid] >= target) {
                end = mid;
            } else {
                start = mid + 1;
            }
        }
        // start == end => [2, 2), so there's only 1 possible position to insert this element
        return start;
    }
}