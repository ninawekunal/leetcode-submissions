class Solution {
    public int maxProduct(int[] nums) {
        if (nums.length == 1) return nums[0];
        
        int maxProduct = nums[0];
        int minProductAtIndex = nums[0];
        int maxProductAtIndex = nums[0];

        // [2,3,-2,4]
        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];
            int a = minProductAtIndex * num;
            int b = maxProductAtIndex * num;
            int currentMin = Math.min(num, Math.min(a, b));
            int currentMax = Math.max(num, Math.max(a, b));
            maxProduct = Math.max(maxProduct, Math.max(currentMin, currentMax));
            // System.out.println("a: " + a + ", b: " + b + ", currentMin: " + currentMin + ", currentMax: " + currentMax + ", maxProduct: " + maxProduct + ", maxProductAtIndex: " + maxProductAtIndex + ", minProductAtIndex: " + minProductAtIndex);

            maxProductAtIndex = currentMax;
            minProductAtIndex = currentMin;
        }

        return maxProduct;
    }
}