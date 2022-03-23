class Solution {
    public int[] findBuildings(int[] heights) {
        
        int runMax = Integer.MIN_VALUE;
        int count = 0;
        for(int i = heights.length - 1; i >= 0; i--){
            if(heights[i] > runMax){
                count++;
                runMax = heights[i];
            }
        }
        int[] result = new int[count];
        
        runMax = Integer.MIN_VALUE;
        int j = result.length - 1;
        for(int i = heights.length - 1; i >=0 ; i--){
            if(heights[i] > runMax){
                result[j--] = i;
                runMax = heights[i];
            }
        }
        return result;
    }
}