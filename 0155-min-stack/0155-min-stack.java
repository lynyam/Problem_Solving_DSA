class MinStack {
    List<Integer> stack;
    Deque<Integer> minima;
    public MinStack() {
        stack = new ArrayList<>();
        minima = new LinkedList<>();
    }
    
    public void push(int value) {
        stack.add(value);
        if (!minima.isEmpty() && value <= minima.peekFirst()) {
            minima.offerFirst(value);
        } else {
            minima.offerLast(value);
        }
    }
    
    public void pop() {
        int value = stack.get(stack.size() - 1);
        stack.remove(stack.size() - 1);
        if (!minima.isEmpty() && value == minima.peekFirst())
            minima.removeFirst();
        else if (!minima.isEmpty() && value == minima.peekLast())
            minima.pollLast();
    }
    
    public int top() {
        return stack.get(stack.size() - 1);
    }
    
    public int getMin() {
        return minima.peekFirst();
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