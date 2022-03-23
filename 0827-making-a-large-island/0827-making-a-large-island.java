class Solution {
    HashMap<Integer, Integer> map;
    public int largestIsland(int[][] grid) {
        // [1, 0]
        // [1, 1]
        
        int maxCount = 0;
        int islandNo = 2;
        map = new HashMap<>();
        
        int[][] directions = {{1, 0}, {-1, 0}, {0, -1}, {0, 1}};
        
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 1){
                    int count = dfs(grid, i, j, islandNo);
                    maxCount = Math.max(count, maxCount);
                    map.put(islandNo++, count);
                }
            }
        }
        
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 0){
                    Set<Integer> set = new HashSet<>();
                    for(int[] direction : directions){
                        int newX = direction[0] + i;
                        int newY = direction[1] + j;
                        if(newX >= 0 && newY >= 0 && newX < grid.length && newY < grid[0].length && grid[newX][newY] != 0){
                            //valid
                            set.add(grid[newX][newY]);
                        }
                    }
                    int value = 1;
                    for(int item: set){
                        value += map.get(item);
                    }
                    set.clear();
                    maxCount = Math.max(maxCount, value);
                }
            }
        }
        
        return maxCount;
        
    }
    
    private int dfs(int[][] grid, int i, int j, int islandNo){
        if(i < 0 || j < 0 || i >= grid.length || j>= grid[0].length || grid[i][j] != 1){
            return 0;
        }
        grid[i][j] = islandNo;
        int left = dfs(grid, i - 1, j, islandNo); //left
        int right = dfs(grid, i + 1, j, islandNo); //right
        int top = dfs(grid, i, j - 1, islandNo); //top
        int bottom = dfs(grid, i, j + 1, islandNo); //bottom
        return left + right + top + bottom + 1;
    }
}