class Solution {
    public boolean validPalindrome(String s) {
        if (s.length() == 1) return true;
        // abc
        // 012
        /**
            l = 0
            r = 3
            l == r -> a == a? -> move inward
            b == c -> No, move right inward.
            b == b? -> yes -> l = 1, r=1
         */
        int left = 0, right = s.length() - 1;
        while (left <= right) {
            char leftChar = s.charAt(left);
            char rightChar = s.charAt(right);
            if (leftChar == rightChar) {
                left++;
                right--;
            } else {
                // Either deleting left character works, or deleting right character works, else it's false
                return isRangePalindrome(s, left + 1, right) || isRangePalindrome(s, left, right - 1);
            }
        }
        return true;
    }

    private boolean isRangePalindrome(String s, int left, int right) {
        while (left <= right) {
            if (s.charAt(left) != s.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
}