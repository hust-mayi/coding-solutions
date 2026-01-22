class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];
        List<Integer> path = new ArrayList<>();
        dfs(path, nums, visited, ans);
        return ans;
    }

    private void dfs(List<Integer> path, int[] nums, boolean[] visited, List<List<Integer>> ans) {
        if(path.size() == nums.length) {
            ans.add(new ArrayList<>(path));
            return;
        }
        for(int i = 0; i < nums.length; i++) {
            if(visited[i]) {
                continue;
            }
            visited[i] = true;
            path.add(nums[i]);
            dfs(path, nums, visited, ans);
            path.remove(path.size() - 1);
            visited[i] = false;
        }
    }
}