class Solution {
    public int compress(char[] chars) {
        if(chars.length == 1){
            return 1;
        }
        
        int i = 0;
        int j = 0;
        
        while(i < chars.length){
            char currentChar = chars[i];
            
            int count = 0;
            while(i < chars.length && chars[i] == currentChar){
                i++;
                count++;
            }
            chars[j++] = currentChar;
            if(count != 1){
                String countString = Integer.toString(count);
                for(int k = 0; k < countString.length(); k++){
                    chars[j++] = countString.charAt(k);
                }
            }
        }
        return j;
    }
}