class Solution {
    public int MAH(int[] arr){
        // To calculate Maximum area of histogram,
        // Calculate NSL first (Nearest Smallest to the Left)
        // Calculate NSR then (Nearest Smallest to the right)
        // Calculate width: NSR - NSL - 1
        // Calculate area: arr[i]*width[i]
        // return area.
        
        ArrayList<Integer> nsl, nsr, area;
        nsl = new ArrayList<Integer>();
        nsr = new ArrayList<Integer>();
        area = new ArrayList<Integer>();
        
        Stack<Pair<Integer, Integer>> st = new Stack();
        
        int pi = -1;
        for(int i = 0;i<arr.length;i++){
            if(st.isEmpty()){
                nsl.add(pi);
            }
            else if(!st.isEmpty() && st.peek().getKey() < arr[i]){
                nsl.add(st.peek().getValue());
            }
            else if(!st.isEmpty() && st.peek().getKey() >= arr[i]){
                while(!st.isEmpty() && st.peek().getKey() >= arr[i]){
                    st.pop();
                }
                if(st.isEmpty()){
                    nsl.add(pi);
                }
                else{
                    nsl.add(st.peek().getValue());
                }
            }
            st.push(new Pair<Integer, Integer>(arr[i], i));
        }
        st.removeAllElements();
        // For NSR
        pi = arr.length;
        for(int i = arr.length-1;i>=0;i--){
            if(st.isEmpty()){
                nsr.add(pi);
            }
            else if(!st.isEmpty() && st.peek().getKey() < arr[i]){
                nsr.add(st.peek().getValue());
            }
            else if(!st.isEmpty() && st.peek().getKey() >= arr[i]){
                while(!st.isEmpty() && st.peek().getKey() >= arr[i]){
                    st.pop();
                }
                if(st.isEmpty()){
                    nsr.add(pi);
                }
                else{
                    nsr.add(st.peek().getValue());
                }
            }
            st.push(new Pair<Integer, Integer>(arr[i], i));
        }
        Collections.reverse(nsr);
        
        for(int i = 0;i<arr.length;i++){
            int width = nsr.get(i) - nsl.get(i) - 1;
            // System.out.println("arr i: " + arr[i] + " width: " + width);
            area.add(width*arr[i]);
        }
        return Collections.max(area);
    }
    public int maximalRectangle(char[][] matrix) {
        if(matrix.length==0){
            return 0;
        }
        int max = 0;
        int[] res = new int[matrix[0].length];
        for(int i = 0;i<matrix.length;i++){
            for(int j = 0;j<matrix[i].length;j++){
                int c = matrix[i][j] - '0';
                if(c == 0){
                    res[j] = 0;
                }
                else{
                    res[j] = res[j] + 1;
                }
            }
            // System.out.println("max is: " + max);
            max = Math.max(max, MAH(res));
        }
        return max;
    }
}





