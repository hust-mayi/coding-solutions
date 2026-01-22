class Solution {
    public TreeNode sortedArrayToBST(int[] nums) {
        // 空数组返回null
        if (nums == null || nums.length == 0) {
            return null;
        }
        // 递归构建BST
        return buildBST(nums, 0, nums.length - 1);
    }

    private TreeNode buildBST(int[] nums, int left, int right) {
        // 递归终止条件
        if (left > right) {
            return null;
        }

        // 选择中间元素作为根节点
        // 使用 left + (right - left) / 2 避免整数溢出
        int mid = left + (right - left) / 2;

        // 创建根节点
        TreeNode root = new TreeNode(nums[mid]);

        // 递归构建左子树
        root.left = buildBST(nums, left, mid - 1);
        // 递归构建右子树
        root.right = buildBST(nums, mid + 1, right);

        return root;
    }
}