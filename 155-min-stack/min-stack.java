class MinStack {

    Stack<Long> st;
    long min;

    public MinStack() {
        st = new Stack<>();
        min = Long.MAX_VALUE;
    }
    
    public void push(int value) {
        if(st.isEmpty()){
            min = value;
            st.add(0L);
        }else{
            st.add(value - min);
            if(value-min<0) min = value;
        }
    }
    
    public void pop() {
        if(!st.isEmpty()){
            long val = st.pop();
            if(val<0) min = min - val;
        }
    }
    
    public int top() {
        if(st.peek()<0) return (int)min;
        return (int) (st.peek() + min);
    }
    
    public int getMin() {
        return (int)min;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */