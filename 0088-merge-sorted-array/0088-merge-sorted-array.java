class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        
        int i = m - 1;           // last valid in nums1
        int j = n - 1;           // last in nums2
        int k = m + n - 1;       // write position

        while (j >= 0) {         // only need to ensure nums2 is placed
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }
    }
}