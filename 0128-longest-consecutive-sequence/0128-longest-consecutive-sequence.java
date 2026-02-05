class Solution {
    public int longestConsecutive(int[] nums) {
        // Finding the start of the sequence.
        // Then we keep finding the nums[i] + 1th element
        // Record their length as we find it
        // Move on to the next start of the sequence.
        // O(n) - since each element here is being touched once at least.
        // To have O(1) lookup, we need a set of numbers

        Set<Integer> set = new HashSet();
        for (int num: nums) set.add(num);

        int i=0;
        int best = 0;
        for (int num: set) {
            if (!set.contains(num - 1)) {
                // Start of a sequence
                int current = num;
                int length = 1;
                while (set.contains(current + 1)) {
                    length += 1;
                    current += 1;
                }
                best = Math.max(best, length);
            }
        }
        return best;
    }
}