// 155. Min Stack
// https://leetcode.com/problems/min-stack/
// Difficulty: Medium

class MinStack {

    private Stack<Pair<Integer, Integer>> stack;

    public MinStack() {
        stack = new Stack<>();
    }

    public void push(int val) {
        var minVal = stack.isEmpty() ? val : Math.min(val, stack.peek().getValue());
        stack.push(new Pair(val, minVal));
    }

    public void pop() {
        stack.pop();
    }

    public int top() {
        return stack.peek().getKey();
    }

    public int getMin() {
        return stack.peek().getValue();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */
