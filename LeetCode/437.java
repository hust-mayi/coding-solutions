//官方题解
class Solution {

    int result = 0;
    HashMap<Long,Integer> mp = new HashMap<>();
    long total = 0;

    public int pathSum(TreeNode root, int targetSum) {
        mp.put(0L,1);
        getResult(root,targetSum);

        return result;
    }

    void getResult(TreeNode root,int targetSum){
        if(root == null){
            return;
        }

        total+=root.val;
        long target = total - targetSum;
        result+=mp.getOrDefault(target,0);
        mp.put(total,mp.getOrDefault(total,0)+1);

        getResult(root.left,targetSum);
        getResult(root.right,targetSum);

        mp.put(total,mp.get(total)-1);
        total-=root.val;
    }
}