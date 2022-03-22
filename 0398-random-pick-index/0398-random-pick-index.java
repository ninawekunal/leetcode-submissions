class Solution {
    
    int[] nums;
    Map<Integer, List<Integer>> map;
    public Solution(int[] nums) {
        this.nums = nums;
        this.map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int num = nums[i];
            if(this.map.containsKey(num)){
                this.map.get(num).add(i);
            }
            else{
                List<Integer> indices = new ArrayList<>();
                indices.add(i);
                this.map.put(num, indices);
            }
        }
    }
    
    public int pick(int target) {
        int size = map.get(target).size();
        int index = map.get(target).get(new Random().nextInt(size));
        return index;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(nums);
 * int param_1 = obj.pick(target);
 */