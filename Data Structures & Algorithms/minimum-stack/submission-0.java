class MinStack {
    Stack<Integer> stack = new Stack<>();
    Stack <Integer> minStack = new Stack<>();

    public MinStack() {
        this.stack = new Stack<>();
        this.minStack = new Stack<>();
    }
    
    public void push(int val) {
        stack.push(val);

        if(minStack.isEmpty()){
            minStack.push(val);
        }
        else if(val<minStack.peek()){
            minStack.push(val);
        }
    }
    
    public void pop() {
        int top = stack.peek();
        if(!minStack.isEmpty() && minStack.peek()==top){
            minStack.pop();
            stack.pop();
        }
        else{
            stack.pop();
        }
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        //if(minStack.isEmpty)
        return minStack.peek();
    }
}
