
class Solution {
    public boolean isValid(String s) {
        // 使用Deque替代Stack，性能更好
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                // 左括号入栈
                stack.push(c);
            } else {
                // 右括号需要检查栈是否为空
                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();
                // 检查括号是否匹配
                if ((c == ')' && top != '(') ||
                        (c == ']' && top != '[') ||
                        (c == '}' && top != '{')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}