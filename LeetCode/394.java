import java.util.*;

class Solution {
    public String decodeString(String s) {
        // 存储重复次数的栈
        Deque<Integer> countStack = new ArrayDeque<>();
        // 存储字符串的栈
        Deque<StringBuilder> stringStack = new ArrayDeque<>();
        // 当前正在构建的字符串
        StringBuilder currentString = new StringBuilder();
        // 当前数字
        int currentNum = 0;

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                // 构建多位数字
                currentNum = currentNum * 10 + (c - '0');
            } else if (c == '[') {
                // 遇到左括号，将当前数字和字符串压栈
                countStack.push(currentNum);
                stringStack.push(currentString);
                // 重置当前状态
                currentNum = 0;
                currentString = new StringBuilder();
            } else if (c == ']') {
                // 遇到右括号，进行解码
                int repeatTimes = countStack.pop();
                StringBuilder decodedString = stringStack.pop();

                // 重复当前字符串 repeatTimes 次
                for (int i = 0; i < repeatTimes; i++) {
                    decodedString.append(currentString);
                }

                // 更新当前字符串
                currentString = decodedString;
            } else {
                // 普通字符，直接添加到当前字符串
                currentString.append(c);
            }
        }

        return currentString.toString();
    }
}