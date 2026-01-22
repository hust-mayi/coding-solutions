class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;

        // 步骤1：遍历所有起点
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == word.charAt(0)) {
                    if (dfs(board, word, i, j, 0)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int row, int col, int index) {
        // 步骤3：终止条件
        if (index == word.length()) {
            return true;  // 已匹配完所有字符
        }

        // 检查边界
        if (row < 0 || row >= board.length ||
                col < 0 || col >= board[0].length) {
            return false;
        }

        // 检查字符是否匹配且未被访问
        if (board[row][col] != word.charAt(index)) {
            return false;
        }

        // 步骤4：标记已访问
        char temp = board[row][col];
        board[row][col] = '#';  // 标记为已访问

        // 步骤5：四个方向搜索
        boolean found = dfs(board, word, row - 1, col, index + 1) ||  // 上
                dfs(board, word, row + 1, col, index + 1) ||  // 下
                dfs(board, word, row, col - 1, index + 1) ||  // 左
                dfs(board, word, row, col + 1, index + 1);   // 右

        // 步骤6：回溯恢复
        board[row][col] = temp;

        return found;
    }
}