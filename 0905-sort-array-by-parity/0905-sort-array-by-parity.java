class Solution {
    public int[] sortArrayByParity(int[] A) {
        int i = 0;  //even bits.
        for(int j=0; j<A.length; j++){
            if(A[j]%2==0){
                //current element is even
                int temp = A[i];
                A[i] = A[j];
                A[j] = temp;
                i++;
            }
        }
        return A;
    }
}