class Solution {
    public boolean isValidBST(TreeNode root) {
        // 初始范围：负无穷到正无穷
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean validate(TreeNode node, long lower, long upper) {
        // 空节点是有效的
        if (node == null) {
            return true;
        }

        // 检查当前节点值是否在范围内
        if (node.val <= lower || node.val >= upper) {
            return false;
        }

        // 递归检查左右子树
        // 左子树的值必须在 (lower, node.val) 范围内
        // 右子树的值必须在 (node.val, upper) 范围内
        return validate(node.left, lower, node.val)
                && validate(node.right, node.val, upper);
    }
}