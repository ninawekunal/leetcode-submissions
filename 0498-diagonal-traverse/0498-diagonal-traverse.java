class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        
        if(mat.length == 0 || mat[0].length == 0){
            return new int[]{};
        }
        
        boolean up = true;
        int rows = mat.length;
        int cols = mat[0].length;
        
        int[] result = new int[rows*cols];
        int i = 0;
        
        int row = 0, col = 0;
        
        while(row < rows && col < cols){
            if(up){
                // go up
                while(row > 0 && col < cols - 1){
                    result[i++] = mat[row--][col++];
                }
                result[i++] = mat[row][col];
                if(col == cols - 1){
                    row++;
                }
                else{
                    col++;
                }
            }
            else{
                // Go down
                while(row < rows - 1 && col > 0){
                    result[i++] = mat[row++][col--];
                }
                result[i++] = mat[row][col];
                if(row == rows - 1){
                    col++;
                }
                else{
                    row++;
                }
            }
            up = !up;
        }
        return result;
    }
}