class Solution {
    public void flatten(TreeNode root) {
        if (root == null) return;

        // 递归展开左右子树
        flatten(root.left);
        flatten(root.right);

        // 保存右子树
        TreeNode right = root.right;

        // 将左子树移到右侧
        if (root.left != null) {
            root.right = root.left;
            root.left = null;

            // 找到左子树的最右节点
            TreeNode leftTail = root.right;
            while (leftTail.right != null) {
                leftTail = leftTail.right;
            }

            // 将原右子树接在后面
            leftTail.right = right;
        }
    }
}