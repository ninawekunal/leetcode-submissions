class Solution {
    public int search(int[] nums, int target) {
        // Get the mid value and determine which side is sorted.
        // Then check if the value could be in the sorted side (our binary search advantage)
        // Else search on the other side.

        int left = 0, right = nums.length - 1;
        // Q. Should we include nums.length or not? 
        // What is our exit condition? 
        // Since we're searching, we need to include the right in comparison too.
        // [4,5,6,0,1,2] -> sorted at index 4.
        // [0,1,2,3,4,5,6] 
        while (left <= right) {
            int mid = left + (right - left)/2;
            if (nums[mid] == target) return mid; // Do we need this condition here? 
            
            if (nums[mid] >= nums[left]) {
                // left part is sorted
                if (target >= nums[left] && target < nums[mid]) {
                    // target could possibly be here
                    right = mid - 1;
                } else left = mid + 1;
            } else {
                // right half is sorted in asc order
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                } else right = mid - 1;
            }
        }
        return -1;
    }
}