class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int[] res = new int[nums.length];
        // it should go from 0 -> n*2
        // Basically we're virtually duplicating the list.
        
        Stack<Integer> st = new Stack<Integer>();
        Arrays.fill(res, -1);
        
        int n = nums.length;
        for(int i=0;i<n*2;i++){
            
            while(!st.isEmpty() && nums[st.peek()] < nums[i%n]){
                res[st.pop()] = nums[i%n];
            }
            
            if(i < n) 
                st.push(i);
        }
        return res;
    }
}