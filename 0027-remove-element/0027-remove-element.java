class Solution {
    public int removeElement(int[] nums, int val) {
        int size = nums.length-1;
        
        int i=0;
        while(i<=size){
            if(nums[i] == val){
                if(nums[size]==val){
                    size--;
                    continue;
                }
                else{
                    int temp = nums[i];
                    nums[i] = nums[size];
                    nums[size] = temp;
                    size--;
                }
            }
            System.out.println(nums[i]);
            i++;
            
        }
        System.out.println("size: " + size);
        return size+1;
    }
}