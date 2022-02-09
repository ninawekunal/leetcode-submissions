class Solution {
    public int countBinarySubstrings(String s) {
        // 001100111 = 6
        // prev = 0, curr = 0, total = 1
        
        int prevCount = 0, currentCount = 1, total = 0;
        
        for(int i=1;i<s.length();i++){
            if(s.charAt(i) != s.charAt(i-1)){
                total += Math.min(prevCount, currentCount);
                prevCount = currentCount;
                currentCount = 1;
            }
            else{
                currentCount += 1;
            }
        }
        total += Math.min(prevCount, currentCount);
        return total;
        
    }
}