class Solution {
    // 全局变量，记录最大直径
    private int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        depth(root);
        return diameter;
    }

    // 计算树的高度，并更新直径
    private int depth(TreeNode node) {
        if (node == null) {
            return 0;
        }

        // 递归计算左右子树高度
        int leftDepth = depth(node.left);
        int rightDepth = depth(node.right);

        // 更新直径：经过当前节点的路径长度 = leftDepth + rightDepth
        diameter = Math.max(diameter, leftDepth + rightDepth);

        // 返回当前节点的高度
        return Math.max(leftDepth, rightDepth) + 1;
    }
}