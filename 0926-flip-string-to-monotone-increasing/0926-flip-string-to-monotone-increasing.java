class Solution {
    public int minFlipsMonoIncr(String s) {
        // 00110
        
        int zeros_to_convert = 0;
        int ones_to_convert = 0;
        
        // Keep iterating till we find the first one.
        int i = 0;
        while(i < s.length() && s.charAt(i) == '0'){
            i++;
        }
        
        // Count the number of ones and zeros to convert.
        // Pick the smaller one.
        while(i < s.length()){
            if(s.charAt(i++) == '0'){
                zeros_to_convert++;
            }
            else{
                ones_to_convert++;
            }
            if(zeros_to_convert > ones_to_convert){
                zeros_to_convert = ones_to_convert;
            }
        }
        return zeros_to_convert;
        
        
    }
}