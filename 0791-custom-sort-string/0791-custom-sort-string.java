class Solution {
    public String customSortString(String order, String s) {
        int[] counts = new int[26];
        
        for(int i = 0; i < s.length(); i++){
            int c = s.charAt(i) - 'a';
            counts[c]++; 
        }
        
        StringBuilder result = new StringBuilder();
        for(char c: order.toCharArray()){
            while(counts[c - 'a'] > 0){
                result.append(c);
                counts[c - 'a']--;
            }
        }
        
        for(int i = 0; i < counts.length; i++){
            int freq = counts[i];
            while(freq > 0){
                result.append((char) (i + 'a'));
                freq--;
            }
        }
        return result.toString();
    }
}