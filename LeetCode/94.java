class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorder(root, result);
        return result;
    }

    private void inorder(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        // 1. 遍历左子树
        inorder(node.left, result);
        // 2. 访问根节点
        result.add(node.val);
        // 3. 遍历右子树
        inorder(node.right, result);
    }
}