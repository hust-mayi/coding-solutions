import java.util.ArrayDeque;
import java.util.Deque;

class MinStack {
    // 主栈：存储所有元素
    private Deque<Integer> stack;
    // 最小栈：存储每个状态下的最小值
    private Deque<Integer> minStack;

    public MinStack() {
        stack = new ArrayDeque<>();
        minStack = new ArrayDeque<>();
    }

    public void push(int val) {
        stack.push(val);
        // 如果最小栈为空，或当前值 <= 最小栈栈顶，则压入当前值
        // 否则压入当前最小值（即最小栈栈顶）
        if (minStack.isEmpty() || val <= minStack.peek()) {
            minStack.push(val);
        } else {
            minStack.push(minStack.peek());
        }
    }

    public void pop() {
        stack.pop();
        minStack.pop();
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
}

