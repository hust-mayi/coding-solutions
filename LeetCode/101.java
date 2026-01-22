class Solution {
    public boolean isSymmetric(TreeNode root) {
        // 空树是对称的
        if (root == null) {
            return true;
        }
        // 检查左右子树是否互为镜像
        return isMirror(root.left, root.right);
    }

    private boolean isMirror(TreeNode t1, TreeNode t2) {
        // 两个节点都为空
        if (t1 == null && t2 == null) {
            return true;
        }
        // 一个为空，一个不为空
        if (t1 == null || t2 == null) {
            return false;
        }
        // 节点值不相等
        if (t1.val != t2.val) {
            return false;
        }
        // 递归检查子树
        return isMirror(t1.left, t2.right) && isMirror(t1.right, t2.left);
    }
}