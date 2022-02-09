class Solution {
    public int largestRectangleArea(int[] heights) {
        // left, right, area.
        // O(3n), O(2n)
        int[] left = new int[heights.length];
        int[] right = new int[heights.length];
        
        Stack<Integer> stack = new Stack();
        // left
        for(int i=0;i<heights.length;i++){
            int current = heights[i];
            while(!stack.isEmpty() && heights[stack.peek()] >= current){
                stack.pop();
            }
            if(stack.isEmpty()){
                left[i] = 0;
            }
            else if(!stack.isEmpty() && heights[stack.peek()] < current){
                left[i] = stack.peek() + 1;
            }
            stack.push(i);
        }
        
        stack.clear();
        
        // right
        for(int i=heights.length - 1; i>=0; i--){
            int current = heights[i];
            while(!stack.isEmpty() && heights[stack.peek()] >= current){
                stack.pop();
            }
            if(stack.isEmpty()){
                right[i] = heights.length - 1;
            }
            else if(!stack.isEmpty() && heights[stack.peek()] < current){
                right[i] = stack.peek() - 1;
            }
            stack.push(i);
        }
        
        int maxArea = Integer.MIN_VALUE;
        // Calculate the max area for each bar.
        for(int i=0; i < heights.length; i++){
            // width = right - left + 1
            // area = height * width ()
            // running max.
            
            int width = right[i] - left[i] + 1;
            int area = heights[i] * width;
            maxArea = Math.max(area, maxArea);
        }
        return maxArea;
        
    }
}