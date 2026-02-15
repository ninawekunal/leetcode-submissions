class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) return false;
        int num = x;
        int rev = 0;
        int rem = 0;
        while (num > 0) {
            rem = num % 10; // 1
            rev = (rev * 10) + rem; // 11
            num = num / 10;
        }
        return rev == x;
    }
}