class Solution {
    public int trap(int[] height) {
        int totalWater = 0;
        Stack<Integer> stack = new Stack();

        for (int i = 0; i < height.length; i++) {
            
            while (!stack.isEmpty() && height[i] > height[stack.peek()]) {
                int mid = stack.pop();
                if (stack.isEmpty()) break;

                int left = stack.peek();
                int width = i - left - 1;
                int boundingHeight = Math.min(height[left], height[i]) - height[mid];
                int area = width * boundingHeight;
                totalWater += area;
            }

            stack.push(i);
        }
        return totalWater;
    }
}