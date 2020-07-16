class Solution {
    public int mySqrt(int x) { 
        // Solution 1
        // return (int) Math.sqrt(x);
        
        // Solution 2
        if(x<=3){
            if(x==0){
                return 0;
            }
            return 1;
        }
        for(long i=1;i<=(x/2)+1;i++){
            if((i*i) == x){
                return (int)i;
            }
            else if((i*i)>x){
                return (int)i-1;
            }
        }
        return x;
    }
}