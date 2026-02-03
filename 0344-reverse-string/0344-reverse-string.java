class Solution {
    public void reverseString(char[] s) {
        // Two cases ->
        // Even length -> "hannah", rev = "hannah"
        // l = 1, r = 4   "012345"
        // Odd length -> "hello", rev = "olleh"
        int left = 0, right = s.length - 1;
        char temp;
        while (left <= right) {
            temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }
    }
}