class Solution {
    public  int merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        List<int[]> reusult = new ArrayList<>();
        int[] curr = intervals[0];
        reusult.append(curr);
        for(int[] interval:intervals){
            if(interval[0]<=curr[1]){
                curr[1] = Math.max(curr[1],interval[1]);
            }else{
                reusult.append(curr);
            }
        }
        return reusult.toArray(new int[reusult.size()][]);
    }
}