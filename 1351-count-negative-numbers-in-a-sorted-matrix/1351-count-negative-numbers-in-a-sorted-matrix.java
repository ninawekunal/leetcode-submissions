class Solution {
    public int countNegatives(int[][] grid) {
        
        // Sol 4: nlogn: 
        
        int count = 0;
        for(int i=0;i<grid.length;i++){
            int start = 0;
            int end = grid[0].length - 1;
            while(start <= end){
                int mid = start + (end - start)/2;
                if(grid[i][mid] < 0){
                    end = mid - 1;
                }
                else{
                    start = mid + 1;
                }
            }
            count += grid[0].length - start;
        }
        
        return count;
        
        // Soln 3: n^2
//         int count = 0;
        
//         for(int i=0;i<grid.length;i++){
//             for(int j=0;j<grid[0].length;j++){
//                 if(grid[i][j] < 0){
//                     count += (grid[0].length - j);
//                     break;
//                 }
//             }
//         }
//         return count;
        
        
        // Soln 1: 
//         int res = 0;
        
//         int total = grid.length * grid[0].length;
//         int c = 0;
        
//         for(int i=0;i<grid.length;i++){
//             for(int j=0;j<grid[0].length;j++){
                
//                 if(grid[i][0] < 0){
//                     i = grid.length;
//                     break;
//                 }
                
//                 if(grid[i][j] < 0){
//                     break;
//                 }
                
//                 c++;
//             }
//         }
        
//         return total - c;
        
        
        // Soln 2 using max heap:
        
//         PriorityQueue<Integer> negative = new PriorityQueue<Integer>(Collections.reverseOrder());
        
//         for(int i=0;i<grid.length;i++){
//             for(int j=0;j<grid[i].length;j++){
//                 if(grid[i][j] < 0){
//                     negative.add(grid[i][j]);
//                 }
//             }
//         }
//         return negative.size();
    }
}