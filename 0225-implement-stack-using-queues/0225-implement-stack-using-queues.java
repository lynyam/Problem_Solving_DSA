class MyStack {
    Queue<Integer> q1 ;
    Queue<Integer> q2 ;
    int front;
    public MyStack() {
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }
    
    public void push(int x) {
        q1.offer(x);
        front = x;
    }
    
    public int pop() {
        while (q1.size() > 1) {
            q2.offer(q1.poll());
        }
        int result = q1.poll();
        while (q2.size() > 0) {
            front = q2.peek();
            q1.offer(q2.poll());
        }
        return result;
    }
    
    public int top() {
        return front;
    }
    
    public boolean empty() {
        return q1.isEmpty() && q2.isEmpty();
    }

    private void fill() {
        while (q1.size() > 0) {
            q2.offer(q1.poll());
        }
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */