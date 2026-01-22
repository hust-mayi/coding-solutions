class Solution {
    private int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        dfs(root);
        return maxSum;
    }

    private int dfs(TreeNode node) {
        if (node == null) {
            return 0;
        }

        // 计算左右子树的贡献值，如果为负则取0（表示不选择该子树）
        int left = Math.max(dfs(node.left), 0);
        int right = Math.max(dfs(node.right), 0);

        // 以当前节点为顶点的路径和
        int currentPathSum = node.val + left + right;
        // 更新全局最大路径和
        maxSum = Math.max(maxSum, currentPathSum);

        // 返回当前节点能提供的最大贡献（只能选择一边）
        return node.val + Math.max(left, right);
    }
}