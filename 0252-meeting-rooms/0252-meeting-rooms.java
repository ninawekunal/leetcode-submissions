class Solution {
    public boolean canAttendMeetings(int[][] intervals) {
        // intervals = [[0,30],[5,10],[15,20]]
        // [[2,4], [7,10]]
        
        if(intervals.length == 0){
            return true;
        }
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);     // Time: O(nlogn)
        // Time: O(n)
        for(int i = 1; i < intervals.length; i++){
            if(intervals[i][0] < intervals[i - 1][1]){
                // Check if there is an overlap.
                return false;
            }
        }
        return true;
    }
}