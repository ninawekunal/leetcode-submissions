class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] temp = new int[nums.length];
        int j=0;
        for(int i=0;i<n;i++){
            if(j>nums.length){
                break;
            }
            temp[j] = nums[i];
            j=j+2;
           
        }
        j = 1;
        for(int i=n;i<nums.length;i++){
            if(j>nums.length){
                break;
            }
            temp[j] = nums[i];
            j=j+2;
        }
     return temp;   
    }
}