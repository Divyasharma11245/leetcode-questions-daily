class Solution {
    private int solve(int idx, int target, int nums[]){
        if(idx==0){
            if(target==0&&nums[0]==0) return 2;
            if(nums[0]==target||target==0) return 1;
            else return 0;
        }
        int notTake = solve(idx-1, target, nums);
        int take = 0;
        if(nums[idx]<=target)
        take = solve(idx-1, target-nums[idx], nums);
        return take+notTake;
    }
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        int sum = 0;
        for(int i = 0; i<n; i++){
            sum+=nums[i];
        }
        if((sum-target)%2!=0||sum-target<0) return 0;
        int actTarget = (sum-target)/2;
        return solve(n-1, actTarget, nums);
    }
}