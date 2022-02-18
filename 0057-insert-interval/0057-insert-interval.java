class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        
        // 1. append non-overlapping smaller intervals first.
        // 2. Start merging overlapping intervals into one single interval.
        // 3. append remaining non-overlapping intervals.
        
        // Time: O(n), Space: O(n)
        
        LinkedList<int[]> result = new LinkedList<>();
        int i = 0, n = intervals.length;
        
        // 1. 
        while(i < n && intervals[i][1] < newInterval[0]){
            // keep adding intervals.
            result.add(intervals[i++]);
        }
        
        // 2.  i -> [3, 5], ni -> [4, 8]
        while(i < n && intervals[i][0] <= newInterval[1]){
            // overlapping interval.
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        result.add(newInterval);
        
        // 3.
        while(i < n){
            result.add(intervals[i++]);
        }
        return result.toArray(new int[result.size()][]);
    }
}