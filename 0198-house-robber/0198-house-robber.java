class Solution {
    private int func(int idx, int[] nums, int[] dp){
        if(idx==0) return nums[0];
        if(idx<0) return 0;
        if(dp[idx]!=-1) return dp[idx];
        int take = nums[idx]+func(idx-2, nums, dp);
        int notTake = 0+func(idx-1, nums, dp);
        return dp[idx] = Math.max(take, notTake);
    }
    public int rob(int[] nums) {
        int n = nums.length;
        int dp[] = new int[n];
        Arrays.fill(dp, -1);
        return func(nums.length-1, nums, dp);
    }
}