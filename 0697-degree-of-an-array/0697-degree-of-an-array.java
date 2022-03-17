class Solution {
    public int findShortestSubArray(int[] nums) {
        // [1,2,2,3,1,4,2], mode = 3
        // {1:2, 2:3, 3:1, 4:1}
        
        HashMap<Integer, Integer> numCounts = new HashMap<>();
        HashMap<Integer, Integer> firstSeen = new HashMap<>();
        
        int mode = 0;
        int degree = Integer.MAX_VALUE;
        for(int i=0; i<nums.length; i++){
            firstSeen.putIfAbsent(nums[i], i);
            numCounts.put(nums[i], numCounts.getOrDefault(nums[i], 0) + 1);
            int freq = numCounts.get(nums[i]);
            if(freq > mode){
                mode = freq;
                degree = i - firstSeen.get(nums[i]) + 1;
            }
            else if(freq == mode){
                // equal
                degree = Math.min(degree, i - firstSeen.get(nums[i]) + 1);
            }
        }
        return degree;
    }
}