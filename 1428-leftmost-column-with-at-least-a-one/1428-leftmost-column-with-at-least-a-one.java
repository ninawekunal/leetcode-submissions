/**
 * // This is the BinaryMatrix's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface BinaryMatrix {
 *     public int get(int row, int col) {}
 *     public List<Integer> dimensions {}
 * };
 */

class Solution {
    public int leftMostColumnWithOne(BinaryMatrix binaryMatrix) {
        int rows = binaryMatrix.dimensions().get(0);
        int cols = binaryMatrix.dimensions().get(1);
        
        // top right: row=0, col=cols-1
        // store col if currentCol < prevCol
        int result = -1;
        int i = 0, j = cols - 1;
        while(i <= rows - 1 && j >= 0){
            if(binaryMatrix.get(i, j) == 0){
                i++;
            }
            else if(binaryMatrix.get(i, j) == 1){
                result = j;
                
                j--;
            }
        }
        return result;
    }
}