class StockSpanner {

    Stack<Pair<Integer, Integer>> st;
    int index;
    
    public StockSpanner() {
        st = new Stack<Pair<Integer, Integer>>();
        index = -1;
    }
    
    public int next(int price) {
        index+=1;
        while(!st.isEmpty() && st.peek().getKey() <= price){
            st.pop();
        }
        if(st.isEmpty()){
            st.push(new Pair<Integer, Integer>(price, index));
            return index+1;
        }
        else{
            int span = st.peek().getValue();
            st.push(new Pair<Integer, Integer>(price, index));
            return (index - span);
        }
        
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */