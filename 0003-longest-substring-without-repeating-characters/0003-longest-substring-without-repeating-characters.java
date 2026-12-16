class Solution {
    public int lengthOfLongestSubstring(String s) {
        // This is a classic sliding window problem
        // Problem is asking us to keep a window of substring (contiguous) as long as freq[chars] in substring == 1;
        // If condition is violated (duplicate character seen), shrink window from the left.
        // We can track if we've seen the character using a Set.
        // When shrinking window, also remove that character from the set.
        int left = 0;
        int longestLen = 0;
        Set<Character> uniques = new HashSet<>();
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            while (uniques.contains(ch) && left < s.length()) {
                uniques.remove(s.charAt(left++));
            }
            uniques.add(ch);
            // Window only contains unique elements
            longestLen = Math.max(longestLen, uniques.size());
        }
        return longestLen;
    }
}