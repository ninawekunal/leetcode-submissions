class Solution {
    public int maxArea(int h, int w, int[] horizontalCuts, int[] verticalCuts) {
        // hC = [1, 3], vC = [1]
        // hC = [1, 3], vC = [1]
        // mH = 2,  h = 2
        // area = 4
        Arrays.sort(horizontalCuts);
        Arrays.sort(verticalCuts);
        
        // Find max height after re ducing.
        long maxHeight = Math.max(horizontalCuts[0], h - horizontalCuts[horizontalCuts.length - 1]);
        for(int i = 1; i < horizontalCuts.length; i++){
            maxHeight = Math.max(maxHeight, horizontalCuts[i] -  horizontalCuts[i - 1]);
        }
        
        // Find max width after reducing
        long maxWidth = Math.max(verticalCuts[0], w - verticalCuts[verticalCuts.length - 1]);
        for(int i = 1; i < verticalCuts.length; i++){
            maxWidth = Math.max(maxWidth, verticalCuts[i] - verticalCuts[i - 1]);
        }
        
        return (int)((maxHeight * maxWidth) % 1000000007);
    }
}