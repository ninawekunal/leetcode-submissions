class Solution {
    public String minRemoveToMakeValid(String s) {
        if(s == "" || s.length() == 0){
            return "";
        }
        
        char[] string = s.toCharArray();
        int count = 0;
        for(int i=0; i < string.length; i++){
            char c = string[i];
            if(c == '('){
                count++;
            }
            else if(c == ')'){
                // closing
                if(count > 0){
                    count--;
                }
                else{
                    string[i] = '0';
                }
            }
        }
        
        count = 0;
        for(int i=string.length - 1; i >= 0; i--){
            char c = string[i];
            if(c == ')'){
                count++;
            }
            else if(c == '('){
                if(count > 0){
                    count--;
                }
                else{
                    string[i] = '0';
                }
            }
        }
        
        StringBuilder sb = new StringBuilder();
        for(char c: string){
            if(c != '0'){
                sb.append(c);
            }
        }
        return sb.toString();
    }
}