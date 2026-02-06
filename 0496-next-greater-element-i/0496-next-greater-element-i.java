class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        // Building a hashmap to store & elements and their nge.
        // Traverse nums2 to find next greater element from that index.
        Map<Integer, Integer> map = new HashMap<>();
        Stack<Integer> stack = new Stack();
        
        for (int num: nums2) {
            map.put(num, -1); // -1 by default set if not found
            while (!stack.isEmpty() && num > stack.peek()) {
                // current num is nge of the top of the stack
                map.put(stack.pop(), num);
            }
            stack.push(num);
        }
        for (int i=0;i<nums1.length;i++) {
            int num = nums1[i];
            nums1[i] = map.get(num);
        }
        return nums1;
    }
}