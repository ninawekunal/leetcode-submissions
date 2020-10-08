class Solution {
    public int reverse(int x) {
        if(x/10==0){
            return x;
        }
        int rem = 0; int temp = x;
        long rev = 0;
        while(temp!=0){
            rem = temp%10;
            rev = rev*10 + rem;
            temp = temp/10;
        }
        if(rev > Integer.MAX_VALUE || rev < Integer.MIN_VALUE){
            return 0;
        }
        return (int)rev;
    }
}