class Solution {
    private int func(int idx, int cost[], int dp[]){
        if(idx==0||idx==1) return 0;
        if(dp[idx]!=-1) return dp[idx];
        int left = func(idx-1, cost, dp)+cost[idx-1];
        int right = func(idx-2, cost, dp)+cost[idx-2];
        return dp[idx] = Math.min(left, right);   
    }
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int dp[] = new int[n+1];
        Arrays.fill(dp, -1);
        return func(cost.length, cost, dp);
    }
}