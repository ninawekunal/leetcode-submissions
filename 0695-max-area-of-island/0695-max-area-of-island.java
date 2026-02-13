class Solution {
    int[][] grid;
    int m, n; // row & col size
    int maxSize = 0;
    public int maxAreaOfIsland(int[][] grid) {
        // The problem here is asking us to find the largest cluster of 1s and return it's size.
        // We can first start by finding 1s, and using DFS, we can visit all it's neighbors and count the num of connected 1s. 
        this.m = grid.length;
        this.n = grid[0].length;
        this.grid = grid;
        for (int i = 0; i < this.m; i++) {
            for (int j = 0; j < this.n; j++) {
                if (this.grid[i][j] == 1) {
                    // start counting now
                    this.countConnectedOnes(i, j);
                }
            }
        }
        return this.maxSize;
    }

    private int countConnectedOnes(int row, int col) {
        // DFS to count num of 1s in the grid.
        // Base case - row/col is out of bounds || cell-value is not a 1 -> it doesn't contribute anything to the total size.
        
        if (row >= this.m || row < 0 || col >= this.n || col < 0 || this.grid[row][col] == 0) return 0;
        // Computational part
        int count = 1;
        grid[row][col] = 0;
        count += countConnectedOnes(row - 1, col);
        count += countConnectedOnes(row + 1, col);
        count += countConnectedOnes(row, col - 1);
        count += countConnectedOnes(row, col + 1);

        // Return something
        this.maxSize = Math.max(this.maxSize, count);
        return count;
    }
}