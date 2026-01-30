class Solution {
    public boolean containsDuplicate(int[] nums) {
        /**
            This is a Set problem
            We will traverse the array once, and keep adding the elements in the Set. 
            Before adding it in the set, we just need to check if we've seen this element previously or not.
         */
        if (nums.length == 1) {
            return false;
        }
        Set<Integer> numbers = new HashSet<>();
        for(int num: nums) {
            if (numbers.contains(num)) {
                return true;
            }
            numbers.add(num);
        }
        return false;
    }
}