class Solution {
    public int numDifferentIntegers(String word) {
        Set<String> numbers = new HashSet<>();
        
        for(int i = 0; i < word.length(); i++){
            if(Character.isDigit(word.charAt(i))){
                StringBuilder number = new StringBuilder();
                while(i < word.length() && Character.isDigit(word.charAt(i))){
                    number.append(word.charAt(i++));
                }
                number = removeLeadingZeros(number);
                numbers.add(number.toString());
            }
        }
        
        return numbers.size();
    }
    
    public StringBuilder removeLeadingZeros(StringBuilder sb){
        int i = 0;
        while(i < sb.length() && sb.charAt(i) == '0'){
            sb.deleteCharAt(i);
        }
        return sb;
    }
    
}