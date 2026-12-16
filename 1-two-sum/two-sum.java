class Solution {
    public int[] twoSum(int[] nums, int target) {
        /**  nums = [2, 7, 11, 15], target = 9
         Need to return indices (this is the key)
         Since we need indices, using two pointers would be cumbersome.
            Why? -> Since we need to keep track of the original indices.
            And two pointers require us to sort the array.

            What other conditions should we look for to disregard two pointers?
            1. If we need to keep track of the indices
            2. Is the input array guaranteed to be sorted?
        */
        /** Can I first implement a n^2 solution?
         Using two pointers, we would have two loops.
         Outer loop could start from left, and inner loop can start from right.
         While traversing, we check the if nums[left] + nums[right] = target?
         If yes, we found our indices, else, decrease right.
        */
        // for (int i=0; i < nums.length; i++) {
        //     for (int j = i+1; j < nums.length; j++) {
        //         if (nums[i] + nums[j] == target) {
        //             return new int[] {i, j};
        //         }
        //     }
        // }
        // return new int[]{};
        // We're going to store the entire array in it with the element's indices
        Map<Integer, Integer> map = new HashMap<>();
        // Traversal to populate the map
        int i=0;
        for (int num: nums) {
            map.put(num, i++);
        }
        System.out.println("Map is: " + map);
        
        // Compute the complement (nums[i]) = target - nums[j]
        int j = 0;
        for(int num: nums) {
            int complement = target - num;
            if (map.containsKey(complement) && j != map.get(complement)) {
                return new int[]{ map.get(complement), j };
            }
            j++;
        }
        return new int[]{};
    }
}