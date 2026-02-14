class Solution {

    public int orangesRotting(int[][] grid) {
        // problem is asking us to compute the maximum shortest distance from the initial rotten cell to each of the fresh cells 
        // We can use BFS to do that since it processes all nodes in level order.

        int m = grid.length;
        int n = grid[0].length;
        
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        int freshFruits = 0;
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int value = grid[i][j];
                if (value == 2) queue.add(new int[]{i, j});
                if (value == 1) freshFruits++;
            }
        }

        if (freshFruits == 0) return 0;

        int[][] directions = new int[][]{{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        int minutes = 0;
        while (!queue.isEmpty() && freshFruits > 0) {
            int size = queue.size(); // no. rotten fruits this minute to process
            while (size > 0) {
                size--;
                int[] cell = queue.poll();
                int row = cell[0];
                int col = cell[1];
                
                for (int[] direction: directions) {
                    int r = row + direction[0];
                    int c = col + direction[1];
                    if (r >= m || r < 0 || c >= n || c < 0) continue;
                    if (grid[r][c] != 1) continue; // only rot fresh 
                    
                    grid[r][c] = 2;
                    queue.offer(new int[]{r, c});
                    freshFruits--;
                }
            }
            minutes++;
        }
        return freshFruits == 0 ? minutes: -1;
    }
}

/**
    pseudoCode: 

    queue = all starting sources 
    steps = 0;
    while(queue.isNotEmpty() AND stillNeedsWork){
        int size = queue.size();
        for (int i = 0; i < size; i++) {
            int node = queue.poll();
            for (valid neighbor in node) {
                mark node as visited
                queue.offer(neighbor)
            }
        }
        steps++;
    }

    */