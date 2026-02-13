class Solution {
    char[][] grid;
    int m, n;
    public int numIslands(char[][] grid) {
        // We want to count all the connected components in the grid.
        // We can run a DFS here to make sure we're visiting all connected components whenever we see an island (1)     
        this.grid = grid;
        int count = 0;
        this.m = this.grid.length; // #rows
        this.n = this.grid[0].length; // # cols
        
        for (int i = 0; i < this.m; i++) {
            for (int j = 0; j < this.n; j++) {
                if (this.grid[i][j] == '1') {
                    count++;
                    visitAllNodes(i, j); // mark all connected 1s as visited (or flip it to 0) 
                }
            }
        }

        return count;
    }

    private void visitAllNodes(int row, int col) {
        // DFS - 3 things
        // Base case - exit condition
        if (row >= this.m || col >= this.n || row < 0 || col < 0 || (grid[row][col] == '0')) return;

        // Computational logic
        // Mark this node as visited
        grid[row][col] = '0';
        
        // Visit all it's neighbors
        visitAllNodes(row-1, col);
        visitAllNodes(row, col - 1);
        visitAllNodes(row + 1, col);
        visitAllNodes(row, col + 1);
    }
}