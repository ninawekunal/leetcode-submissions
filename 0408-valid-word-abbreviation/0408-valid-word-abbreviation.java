class Solution {
    public boolean validWordAbbreviation(String word, String abbr) {
        
        if(abbr.length() > word.length()){
            return false;
        }
        int aP = 0, wP = 0;
        
        while(aP < abbr.length()){
            char c = abbr.charAt(aP);
            if(Character.isDigit(c)){
                if(c == '0'){
                    return false;
                }
                StringBuilder sb = new StringBuilder();
                while(aP < abbr.length() && Character.isDigit(abbr.charAt(aP))){
                    sb.append(abbr.charAt(aP));
                    aP++;
                }
                wP += Integer.parseInt(sb.toString());
            }
            else{
                if(aP >= abbr.length() || wP >= word.length() || abbr.charAt(aP) != word.charAt(wP)){
                    return false;
                }
                aP++;
                wP++;
            }
        }
        
        if(wP != word.length()){
            return false;
        }
        return true;
    }
}