class Solution {
    public int firstUniqChar(String s) {
        // Time: O(n) + O(n)
        // Space: O(26) -> O(1)
        char[] charCount = new char[26];
        for(char c: s.toCharArray()){
            charCount[c - 'a']++;
        }
        
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(charCount[c - 'a'] == 1){
                return i;
            }
        }
        return -1;
    }
}