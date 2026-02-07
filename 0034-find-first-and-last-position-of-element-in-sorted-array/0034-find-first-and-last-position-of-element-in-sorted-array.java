class Solution {
    public int[] searchRange(int[] nums, int target) {
        // nums = [5,7,7,8,8,10], target = 8, o/p = [3, 4]
        // nums = [5,7,7,8,8,10], target = 6, op = [-1, -1]
        //        [0,1,2,3,4,5], t = 8
        // start = 0, end = 6, mid = 3
        // nums[mid] >= target -> end = mid = 3
        // [0, 3] -> 3/2 = mid = 1, nums[mid] = 7 < 8 = target -> move right -> start = mid + 1 = 2
        // [2, 3] -> 5/2 = mid = 2, nums[mid] = 7 < 8 = target -> move right -> start = mid + 1 = 3
        // [3, 3] -> break & return 8 -> to search for 8 or pos where 8 can be inserted.

        // Now we'll have the first index -> if start == end, else -> return [-1, -1]
        // Now, to find the last index, we can search for where the target + 1 exists/should insert using the same logic and subtract -1 from that index -> Since it's sorted.
        if (nums.length == 0) return new int[] {-1,-1};
        int left = 0;
        int right = nums.length;
        while (left < right) {
            int mid = left + (right - left)/2;
            if (nums[mid] >= target) {
                // mid could be the target or answer could be at left
                right = mid;
            } else left = mid + 1;
        }
        System.out.println(left + "-" + right);
        if (left == nums.length || nums[left] != target) return new int[] {-1,-1};
        // left -> first occurrence of target.
        int[] result = new int[] {left, left};
        // I'll search for target + 1, and subtract 1 from the index found
        right = nums.length;
        while (left < right) {
            int mid = left + (right - left)/2;
            if (nums[mid] >= target+1) right = mid;
            else left = mid + 1;
        }
        result[1] = left-1;
        return result;
    }
}