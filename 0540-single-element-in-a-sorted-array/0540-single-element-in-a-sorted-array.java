class Solution {
    public int singleNonDuplicate(int[] nums) {
        
        int start = 0;
        int end = nums.length - 1;
        
        while(start < end){
            int mid = start + (end - start)/2;
            
            if(nums[mid] == nums[mid-1]){
                if((mid - start + 1)%2 == 0){
                    start = mid + 1;
                }
                else{ 
                    end = mid;
                }
            }
            else if(nums[mid] == nums[mid+1]){
                if((end - mid + 1)%2 == 0){
                    end = mid - 1;
                }
                else{
                    start = mid;
                }
            }
            else{
                return nums[mid];
            }
        }
        return nums[start];
    }
}