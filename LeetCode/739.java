import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];
        // 使用栈存储索引（单调递减栈）
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            int currentTemp = temperatures[i];

            // 当栈不为空且当前温度大于栈顶索引对应的温度时
            while (!stack.isEmpty() && currentTemp > temperatures[stack.peek()]) {
                // 弹出栈顶索引
                int prevIndex = stack.pop();
                // 计算天数差
                answer[prevIndex] = i - prevIndex;
            }

            // 将当前索引压入栈中
            stack.push(i);
        }

        // 栈中剩余的索引对应的answer值保持为0（初始化时就是0）
        return answer;
    }
}