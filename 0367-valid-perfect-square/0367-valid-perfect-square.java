class Solution {
    public boolean isPerfectSquare(int num) {
        long i;
        for(i=1;i*i<=num;i=i*2){
            
        }
        System.out.println("i: " + i);
        for(int j=(int)i/2;j<=i;j++){
            if(j*j==num){
                return true;
            }
        }
        return false;
    }
}