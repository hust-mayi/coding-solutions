import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        // 新鲜橘子数量
        int freshCount = 0;
        Queue<int[]> queue = new LinkedList<>();

        // 初始化：统计新鲜橘子，将腐烂橘子加入队列
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    freshCount++;
                } else if (grid[i][j] == 2) {
                    queue.offer(new int[]{i, j});
                }
            }
        }

        // 如果没有新鲜橘子，直接返回0
        if (freshCount == 0) {
            return 0;
        }

        int minutes = 0;
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        // BFS
        while (!queue.isEmpty()) {
            int size = queue.size();
            boolean rottenThisRound = false;

            // 处理当前分钟的所有腐烂橘子
            for (int i = 0; i < size; i++) {
                int[] current = queue.poll();
                int x = current[0];
                int y = current[1];

                // 向四个方向传播腐烂
                for (int[] dir : directions) {
                    int newX = x + dir[0];
                    int newY = y + dir[1];

                    if (newX >= 0 && newX < m && newY >= 0 && newY < n && grid[newX][newY] == 1) {
                        // 腐烂新鲜橘子
                        grid[newX][newY] = 2;
                        queue.offer(new int[]{newX, newY});
                        freshCount--;
                        rottenThisRound = true;
                    }
                }
            }

            // 如果这一轮有新鲜橘子腐烂，分钟数加1
            if (rottenThisRound) {
                minutes++;
            }
        }

        // 检查是否还有新鲜橘子
        return freshCount == 0 ? minutes : -1;
    }
}