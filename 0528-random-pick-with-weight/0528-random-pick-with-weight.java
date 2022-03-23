class Solution {
    int[] cumSums;
    int totalSum;
    public Solution(int[] w) {
        int cumSum = 0;
        cumSums = new int[w.length];
        for(int i = 0; i < w.length; i ++){
            cumSum += w[i];
            this.cumSums[i] = cumSum;
        }
        this.totalSum = cumSum;
    }
    
    public int pickIndex() {
        int target = new Random().nextInt(totalSum);
        int index = search(target);
        
        return index;
    }
//     cumSums = [1, 3, 5]
    public int search(int target){
        int start = 0;
        int end = cumSums.length - 1;
        
        while(start < end){
            int mid = start + (end - start)/2;
            if(cumSums[mid] > target){
                end = mid;
            }
            else{
                start = mid + 1;
            }
        }
        return start;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(w);
 * int param_1 = obj.pickIndex();
 */