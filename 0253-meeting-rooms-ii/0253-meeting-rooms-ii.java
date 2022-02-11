class Solution {
    public int minMeetingRooms(int[][] intervals) {
        
        // intervals = [[0,30],[5,10],[15,20]]
        
        Arrays.sort(intervals, (a, b)-> a[0] - b[0]);
        
        PriorityQueue<Integer> activeConferences = new PriorityQueue<>();
        
        activeConferences.add(intervals[0][1]);
        
        for(int i=1;i<intervals.length;i++){
            int currentStart = intervals[i][0];
            if(currentStart >= activeConferences.peek()){
                activeConferences.poll();
            }
            
            activeConferences.add(intervals[i][1]);
        }
        return activeConferences.size();
    }
}