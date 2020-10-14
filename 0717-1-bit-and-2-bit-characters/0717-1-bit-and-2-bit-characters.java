class Solution {
    public boolean isOneBitCharacter(int[] bits) {
        int start = 0;
        boolean isOneBit = false;
        //[1,1,0]
        for(int i=0;i<bits.length;i++){
            if(bits[i] == 1 && start==0){
                isOneBit = false;
                start++;
            }
            else if((bits[i] == 0 || bits[i] == 1) && start>0){
                // Since this is the second bit
                // Reset start to indicate 2nd bit ended and the next bit should start.
                start = 0;
                isOneBit = false;
            }
            else if(bits[i] == 0 && start == 0){
                isOneBit = true;
                start = 0;
            }
        }
        return isOneBit;
    }
}