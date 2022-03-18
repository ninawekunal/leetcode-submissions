class Solution {
    public String longestPalindrome(String s) {
        String result = "";
        int resLen = 0;
        
        for(int i = 0; i < s.length(); i++){
            // For odd length
            int left = i, right = i;
            while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
                 // palindrome
                int palin_len = right - left + 1;
                if(palin_len > resLen){
                    result = s.substring(left, right + 1);
                    resLen = palin_len;
                }
                left--;
                right++;
            }
            
            // even length
            left = i;
            right = i + 1;
            while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
                 // palindrome
                int palin_len = right - left + 1;
                if(palin_len > resLen){
                    result = s.substring(left, right + 1);
                    resLen = palin_len;
                }
                left--;
                right++;
            }
        }
        return result;
    }
}