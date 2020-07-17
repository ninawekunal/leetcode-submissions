class Solution {
    public int addDigits(int num) {
        int rem = 0, res = 0;
        while(num>0){
            rem = num%10;
            res += rem;
            num /= 10;
            if(num==0){
                if(res/10==0){
                    return res;
                }
                num = res;
                res = 0;
            }
        }
        return res;
    }
}