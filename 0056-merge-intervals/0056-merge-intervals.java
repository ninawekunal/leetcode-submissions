class Solution {
    public int[][] merge(int[][] intervals) {
        if(intervals.length <= 1){
            return intervals;
        }
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        
        List<int[]> result = new ArrayList<>();
        result.add(intervals[0]);
        
        for(int i = 1; i < intervals.length; i++){
            int size = result.size();
            if(result.get(size - 1)[1] >= intervals[i][0]){
                result.get(size - 1)[0] = Math.min(result.get(size - 1)[0], intervals[i][0]);
                result.get(size - 1)[1] = Math.max(result.get(size - 1)[1], intervals[i][1]);
            }
            else{
                result.add(intervals[i]);
            }
        }
        return result.toArray(new int[result.size()][2]);
    }
}