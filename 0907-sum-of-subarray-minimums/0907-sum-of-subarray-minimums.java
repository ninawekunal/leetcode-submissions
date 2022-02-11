class Solution {
    public int sumSubarrayMins(int[] arr) {
        // arr = [3,1,2,4]
        
        int[] left = new int[arr.length];
        int[] right = new int[arr.length];
        
        long result = 0;
        long mod = (int) 1e9 + 7;
        
        Stack<int[]> stack = new Stack();
        for(int i=0;i<arr.length;i++){
            int count = 1;
            while(!stack.isEmpty() && stack.peek()[0] > arr[i]){
                count += stack.pop()[1];
            }
            stack.push(new int[]{arr[i], count});
            left[i] = count;
        }
        stack.clear();
        for(int i=arr.length - 1;i>=0;i--){
            int count = 1;
            while(!stack.isEmpty() && stack.peek()[0] >= arr[i]){
                count += stack.pop()[1];
            }
            stack.push(new int[]{arr[i], count});
            right[i] = count;
        }
        
        for(int i=0;i<arr.length;i++){
            result = (result + (long)arr[i]*left[i]*right[i]) % mod;
        }
        return (int)result;
     }
}