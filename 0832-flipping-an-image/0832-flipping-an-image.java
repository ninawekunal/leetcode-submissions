class Solution {
    public int[][] flipAndInvertImage(int[][] A) {
        for(int i=0;i<A.length;i++){
            int low = 0, high=A[i].length-1;
            while(low<=high){
                if(A[i][low]==A[i][high]){
                    if(A[i][low]==1){
                        A[i][low] = 0;
                        A[i][high] = 0;
                    }
                    else{
                        A[i][low] = 1;
                        A[i][high] = 1;
                    }
                }
                high--;
                low++;
            }
        }
        return A;
    }
}