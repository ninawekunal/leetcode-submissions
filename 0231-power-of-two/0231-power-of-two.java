class Solution {
    public boolean isPowerOfTwo(int n) {
        long pow = 1;
        while(pow<=n){
            System.out.println(pow);
            if(pow==n){
               return true; 
            }
            pow = pow*2;
        }
        return false;
    }
}