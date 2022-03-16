class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length == 0){
            return "";
        }
        if(strs.length == 1){
            return strs[0];
        }
        StringBuilder longestCommonPrefix = new StringBuilder();
        
        int i = 0;
        while(i < strs[0].length()){
            char compare = strs[0].charAt(i);
            for(int j = 1; j < strs.length; j++){
                if(i < strs[j].length() && strs[j].charAt(i) != compare){
                    return longestCommonPrefix.toString();
                }
                if(i >= strs[j].length()){
                    return longestCommonPrefix.toString();
                }
            }
            longestCommonPrefix.append(compare);
            i++;
        }
        
        
        return longestCommonPrefix.toString();
    }
}