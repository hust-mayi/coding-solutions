//官方题解
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        //首先最近公共祖先一定是存在的
        //方法递归查找pq两个节点，如果查到了直接返回p或者q节点
        //最近的公共祖先一定满足一个条件，就是左子树和右子树分别右P或者q，或者是p的子树有q或者是q子树有p，三个必须有一个满足的
        return getResult(root,p,q);

    }
    //定义递归函数
    private TreeNode getResult(TreeNode node,TreeNode p,TreeNode q){
        if(node == null || node == p || node == q){
            //如果满足其中一个直接返回这个节点
            //如果为null，不用找了
            //如果是p就返回p节点
            //如果是q就返回q节点
            return node;
        }

        //如果没有找到就递归调用查左子树和右子树
        TreeNode leftNode = getResult(node.left,p,q);
        TreeNode rightNode = getResult(node.right,p,q);
        if(leftNode!=null && rightNode!=null){
            //说明这个就是要查的节点
            return node;//因为它的左子树中有p或者q，右子树也有p或者q
        }
        if(leftNode!=null && rightNode == null){
            //这里分为查到了，则返回的leftNode就是目标节点
            //如果是没有查到，这个就是p或者q节点
            return leftNode;
        }
        if(leftNode == null && rightNode !=null){
            return rightNode;
        }
        return null;

    }
}