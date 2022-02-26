class Solution {
    public void moveZeroes(int[] nums) {
        // [1,3,12,0,0], count = 2
        //         ^
        int count = 0;
        int j = 0;
        for(int i = 0;i < nums.length; i++){
            if(nums[i] == 0){
                count++;
            }
            else{
                nums[j++] = nums[i]; 
            }
        }
        while(count >= 0 && j < nums.length){
            nums[j++] = 0;
            count--;
        }
    }
}