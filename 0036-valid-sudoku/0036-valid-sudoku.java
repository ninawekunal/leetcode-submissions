class Solution {
    public boolean isValidSudoku(char[][] board) {
        /**
            3 things needs to be validated for each cell that's filled: 
                - in the same row the same value doesn't appear.
                - in the same column, the same val doesn't appear
                - in the same subbox, the same val doesn't appear, 
            If no falses are returned, the board is valid.
        
         */   
        
        Set<String> rows = new HashSet<>();
        Set<String> cols = new HashSet<>();
        Set<String> quads = new HashSet<>();
        
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') continue;
                int val = board[i][j] - '0';

                String row = val + "," + i;
                String col = val + "," + j;
                int q = ((i/3) * 3) + (j/3);
                String quad = val + "," + q;
                if (rows.contains(row) || cols.contains(col) || quads.contains(quad)) {
                    return false;
                }

                rows.add(row);
                cols.add(col);
                quads.add(quad);
            }
        }
        return true;
    }
}