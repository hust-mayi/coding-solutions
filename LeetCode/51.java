import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];

        // 初始化棋盘
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        // 开始回溯
        backtrack(board, 0, result);
        return result;
    }

    private void backtrack(char[][] board, int row, List<List<String>> result) {
        // 终止条件：所有行都放置了皇后
        if (row == board.length) {
            result.add(constructSolution(board));
            return;
        }

        // 在当前行的每一列尝试放置皇后
        for (int col = 0; col < board.length; col++) {
            // 检查当前位置是否安全
            if (isSafe(board, row, col)) {
                // 放置皇后
                board[row][col] = 'Q';

                // 递归放置下一行的皇后
                backtrack(board, row + 1, result);

                // 回溯：移除皇后
                board[row][col] = '.';
            }
        }
    }

    // 检查位置(row, col)是否可以放置皇后
    private boolean isSafe(char[][] board, int row, int col) {
        // 检查同一列
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }

        // 检查左上对角线
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        // 检查右上对角线
        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        return true;
    }

    // 将棋盘转换为字符串列表
    private List<String> constructSolution(char[][] board) {
        List<String> solution = new ArrayList<>();
        for (char[] row : board) {
            solution.add(new String(row));
        }
        return solution;
    }
}