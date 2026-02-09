class Solution {
    public boolean isPalindrome(String s) {
        // classic two pointer approach
        if (s.length() == 1) return true;
        int start = 0;
        int end = s.length() - 1;
        s = s.toLowerCase();
        while (start <= end) {
            char leftChar = s.charAt(start);
            char rightChar = s.charAt(end);
            if (!isValidChar(leftChar)) start++;
            else if (!isValidChar(rightChar)) end--;
            else {
                if (leftChar != rightChar) return false;
                start++;
                end--;
            }
        }
        return true;
    }

    private boolean isValidChar(char c) {
        return Character.isDigit(c) || Character.isLetter(c);
    }
}