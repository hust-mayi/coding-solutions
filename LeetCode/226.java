class Solution {
    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;

        // 交换左右子树
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        // 递归翻转
        invertTree(root.left);
        invertTree(root.right);

        return root;
    }
}