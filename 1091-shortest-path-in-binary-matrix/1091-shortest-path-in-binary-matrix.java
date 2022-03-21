class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length; int m = grid[0].length;
        if(grid[0][0] != 0 || grid[n - 1][m - 1] != 0){
            return -1;
        }
        
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{0, 0});
        grid[0][0] = 1;
        
        while(!queue.isEmpty()){
            int[] current = queue.poll();
            
            int curRow = current[0];
            int curCol = current[1];
            int distance = grid[curRow][curCol];
            
            if(curRow == n-1 && curCol == m-1){
                return distance;
            }
            
            for(int[] neighbor: getNeighbors(curRow, curCol, grid)){
                int nRow = neighbor[0];
                int nCol = neighbor[1];
                queue.add(new int[]{nRow, nCol});
                grid[nRow][nCol] = distance + 1;
            }
        }
        
        return -1;
        
    }
    
    private static final int[][] directions = 
        new int[][]{{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};
    
    private List<int[]> getNeighbors(int row, int col, int[][] grid){
        List<int[]> neighbors = new ArrayList<>();
        for(int[] direction: directions){
            int newRow = row + direction[0];
            int newCol = col + direction[1];
            
            if(newRow < 0 || newRow >= grid.length || newCol < 0 || newCol >= grid[0].length || grid[newRow][newCol] != 0){
                continue;
            }
            neighbors.add(new int[]{newRow, newCol});
        }
        
        return neighbors;
    }
}