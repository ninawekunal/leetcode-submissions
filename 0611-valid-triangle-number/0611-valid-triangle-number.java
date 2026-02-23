class Solution {
    public int triangleNumber(int[] nums) {
        /**
            [4,2,3,4]
            [2,3,4,4]
            nums[l] + nums[r] > nums[i]
         */
        int count = 0;
        Arrays.sort(nums);

        for (int i = nums.length - 1; i>1; i--) {
            int l = 0; 
            int r = i - 1;
            while (l < r) {
                int twoSum = nums[l] + nums[r];
                if (twoSum > nums[i]) {
                    count += (r - l);
                    r--;
                } else {
                    l++;
                }
            }
        }
        return count;
    }
}