class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int max = 0;
        for (int num: nums) {
            max = Math.max(num, max);
        }
        int left = 1;
        int right = max;
        while (left <= right) {
            int mid = left + (right - left)/2;
            if (divideAndGetSum(nums, mid) <= threshold) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
    public int divideAndGetSum(int[] nums, int divisor) {
        // return the sum of all elements after dividing each element by the divisor and taking ceil
        int totalSum = 0;
        for (int num: nums) {
            double division = (double) num / divisor;
            int div = (int) Math.ceil(division);
            totalSum += div;
        }
        return totalSum;
    }
}