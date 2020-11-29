class MinStack {

    /** initialize your data structure here. */
    Stack<Integer> st;
    Stack<Integer> ss;
    public MinStack() {
        st = new Stack();
        ss = new Stack();
    }
    
    public void push(int x) {
        
        st.push(x);
        if(ss.isEmpty() || ss.peek() >= x){
            ss.push(x);
        }
        // System.out.println("Push: Stack: " + st + " sstack: " + ss);
    }
    
    public void pop() {
        if(st.isEmpty()){
            return;
        }
        else{
            if(!ss.isEmpty()){
                
                int stp = st.peek();
                int ssp = ss.peek();
                if(stp == ssp){
                // Remove this element
                    st.pop();
                    ss.pop();
                    //System.out.println("pop: Stack p: " + st.peek() + " sstack p: " + ss.peek());
                }
                else{
                    st.pop();
                }
            }
            else{
                st.pop();
            }
        }
        // System.out.println("Pop: Stack: " + st + " sstack: " + ss);
    }
    
    public int top() {
        if(st.isEmpty()){
            return -1;
        }
        else{
            return st.peek();
        }
    }
    
    public int getMin() {
        if(ss.isEmpty()){
            return -1;
        }
        else{
            return ss.peek();
        }
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(x);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */