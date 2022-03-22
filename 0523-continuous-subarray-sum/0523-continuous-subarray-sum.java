class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        
        int cumSum = 0;
        for(int i=0; i < nums.length; i++){
            cumSum += nums[i];
            int rem = cumSum % k;
            if(!map.containsKey(rem)){
                map.put(rem, i);
            }
            else if(map.containsKey(rem) && (i - map.get(rem)) > 1){
                return true;
            }
        }
        return false;
    }
}