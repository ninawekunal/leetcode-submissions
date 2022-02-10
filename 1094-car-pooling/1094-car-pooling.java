class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        
        // trips = [[2,1,4], [2,4,8], [3,3,7]], capacity = 5
        // passengers = 5
        // Heaps -> minHeap -> trips[i][2]
        
        Arrays.sort(trips, (a, b)->a[1] - b[1]);
        
        int passengers = 0;
        PriorityQueue<int[]> activeTrips = new PriorityQueue<>((a, b)-> a[2] - b[2]);
        
        for(int i=0;i<trips.length;i++){
            int currentStart = trips[i][1];
            while(!activeTrips.isEmpty() && currentStart >= activeTrips.peek()[2]){
                // Drop people off.
                passengers -= activeTrips.poll()[0];
            }
            
            passengers += trips[i][0];
            activeTrips.add(trips[i]);
            
            if(passengers > capacity){
                return false;
            }
        }
        
        return true;
        
        
    }
}