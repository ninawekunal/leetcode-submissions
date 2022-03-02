class Solution {
    public int maxArea(int[] heights) {
        // Time: O(n), Space: O(1)
        int start = 0, end = heights.length - 1;
        int maxArea = Integer.MIN_VALUE;
        while(start < end){
            int width = end - start;
            int height = Math.min(heights[start], heights[end]);
            int area = width * height;
            maxArea = Math.max(maxArea, area);
            
            if(heights[start] < heights[end]){
                start++;
            }
            else{
                end--;
            }
        }
        
        return maxArea;
    }
}