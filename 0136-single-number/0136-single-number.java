class Solution {
    public int singleNumber(int[] nums) {
        
        // Runtime : O(n), Space: O(n)
        HashMap<Integer, Integer> hash = new HashMap<Integer, Integer>();
        for(int i=0;i<nums.length;i++){
            if(hash.containsKey(nums[i])){
                hash.put(nums[i], hash.get(nums[i])+1);
            }
            else{
                hash.put(nums[i], 1);
            }
        }
        for(Map.Entry<Integer, Integer> e: hash.entrySet()){
            System.out.println(e.getKey() + ":" + e.getValue());
            if(e.getValue() == 1){
                return e.getKey();
            }
        }
        
        
        
        
        
        
        
        throw new IllegalArgumentException();
    }
}