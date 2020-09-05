class Solution {
    public int thirdMax(int[] nums) {
        Integer max = null, sMax = null, tMax = null;
        for(Integer num:nums){
            if(num.equals(max) || num.equals(sMax) || num.equals(tMax)){
                continue;
            }
            if(max==null || num>max){
                tMax = sMax;
                sMax = max;
                max = num;
            } 
            else if(sMax==null || num>sMax){
                tMax = sMax;
                sMax = num;
            }
            else if(tMax==null || num>tMax){
                tMax = num;
            }
        }
        if(tMax==null){
            return max;
        }
        return tMax;
    }
}