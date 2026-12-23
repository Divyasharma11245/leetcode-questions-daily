class Solution {
    private boolean solve(int idx, int target, int[] nums, int dp[][]){
        if(target==0) return true;
        if(idx==0) return nums[idx]==target;
        if(dp[idx][target]!=-1) return dp[idx][target]==1;
        boolean notTake = solve(idx-1, target, nums, dp);
        boolean take = false;
        if(nums[idx]<=target){
            take = solve(idx-1, target-nums[idx], nums, dp);
        }
        if(take||notTake) dp[idx][target]=1;
        else dp[idx][target] = 0;
        return take||notTake;
    }
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for(int i = 0; i<n; i++){
            sum+=nums[i];
        }
        if(sum%2!=0) return false;
        int dp[][] = new int[n][sum/2+1];
        for(int i = 0; i<n; i++){
            Arrays.fill(dp[i], -1);
        }
        return solve(n-1, sum/2, nums, dp);
    }
}