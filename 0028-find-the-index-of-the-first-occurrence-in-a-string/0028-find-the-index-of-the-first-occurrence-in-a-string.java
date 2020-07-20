class Solution {
    public int strStr(String haystack, String needle) {
        
        // Solution 2:
        
        int answer = -1;
        boolean flag;
        for(int i=0;i<haystack.length()-needle.length()+1;i++){
            String sub = haystack.substring(i, i+needle.length());
            flag = sub.equals(needle);
            if(flag){
                answer = i;
                break;
            }
        }
        return answer;
        
        
        
        
        
        
        
        // Solution 1:
        // if(needle.length()==0){
        //     return 0;
        // }
        // if(needle.length()>haystack.length()){
        //     return -1;
        // }
        
        // for(int i=0;i<haystack.length();i++){
        //     int k = i, j=0;
        //     while(j<needle.length() && k<haystack.length()){
        //         if(haystack.charAt(k)==needle.charAt(j)){
        //             j++;
        //         }
        //         else{
        //             break;
        //         }
        //         k++;
        //     }
        //     if(j==needle.length()){
        //         return i;
        //     }
        // }
        // return -1;
        
    }
}