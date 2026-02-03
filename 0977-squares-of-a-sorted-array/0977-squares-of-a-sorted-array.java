class Solution {
    public int[] sortedSquares(int[] nums) {
        // We're given one crucial piece of information -> original array is sorted in asc order.
        // i.e. The largest square values would be at the two ends.
        // So, we move two pointers from left and right inward.
        // Comparing abs values of them -> if left > right -> square & put right all the way at the end of the result array
        // If right < left -> square & put left instead to the end.
        // keep going inward this way.
        int[] result = new int[nums.length];

        int left = 0, right = nums.length - 1;
        int write = nums.length - 1;
        while(left <= right) {
            int leftVal = nums[left];
            int rightVal = nums[right];
            if (Math.abs(leftVal) >= Math.abs(rightVal)) {
                result[write--] = leftVal*leftVal;
                left++;
            } else if (Math.abs(rightVal) > Math.abs(leftVal)) {
                result[write--] = rightVal*rightVal;
                right--;
            }
        }
        return result;
    }
}