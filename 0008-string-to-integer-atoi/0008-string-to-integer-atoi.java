class Solution {
    public int myAtoi(String s) {
        int flag = 1;
        s = s.trim();
        int i = 0;
        long result = 0;
        if(s.length()==0 || s==null){
            return 0;
        }
        if(s.charAt(0) == '-' || s.charAt(0) == '+'){
            if(s.charAt(0) == '-'){
                flag = -1;
            }
            i++;
        }
        
        for(; i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                int num = s.charAt(i) - '0';
                result = result*10 + num;
                
                if(result > Integer.MAX_VALUE){
                    if(flag == -1){
                        return Integer.MIN_VALUE;
                    }
                    else{
                        return Integer.MAX_VALUE;
                    }
                }
            }
            else{
                return (int)result*flag;
            }
        }
        return (int) result*flag;
    }
}