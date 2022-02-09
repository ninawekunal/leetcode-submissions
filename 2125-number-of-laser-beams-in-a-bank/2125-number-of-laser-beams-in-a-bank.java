class Solution {
    public int numberOfBeams(String[] bank) {
        // ["011001","000000","010100","001000"]
        
        int currentCount = 0, prevCount = 0, totalBeams = 0;
        
        for(String floor: bank){
            for(char f: floor.toCharArray()){
                if(f == '1'){
                    currentCount += 1;
                }
            }
            if(currentCount != 0){
                totalBeams += prevCount*currentCount;
                prevCount = currentCount;
                currentCount = 0;
            }
        }
        return totalBeams;   
    }
}