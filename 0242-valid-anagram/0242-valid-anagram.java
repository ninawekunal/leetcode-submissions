class Solution {
    public boolean isAnagram(String s, String t) {
        // We could solve this in logN or n
        if (s.length() != t.length()) return false;
        char[] sArray = s.toCharArray();
        Arrays.sort(sArray);
        char[] tArray = t.toCharArray();
        Arrays.sort(tArray);
        return Arrays.compare(sArray, tArray) == 0;
    }
}