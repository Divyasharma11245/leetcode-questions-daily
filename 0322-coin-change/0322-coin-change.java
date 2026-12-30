class Solution {
    private long solve(int idx, int amount, int coins[], long dp[][]){
        if(idx==0){
            if(amount%coins[idx]==0){
                return amount/coins[idx];
            }else{
                return Integer.MAX_VALUE;
            }
        }
        if(dp[idx][amount]!=-1) return dp[idx][amount];
        long notTake = solve(idx-1, amount, coins, dp);
        long take = Integer.MAX_VALUE;
        if(coins[idx]<=amount){
            take = 1+solve(idx, amount-coins[idx], coins, dp);
        }
        return dp[idx][amount] = Math.min(take, notTake);
    } 
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        long prev[] = new long[amount+1];

        for(int i = 0; i<=amount; i++){
            if(i%coins[0]==0) prev[i] = i/coins[0];
            else prev[i] = Integer.MAX_VALUE;
        }


        for(int i = 1; i<n; i++){
            long curr[] = new long[amount+1];
            for(int j = 0; j<=amount; j++){
                long notTake = prev[j];
                long take = Integer.MAX_VALUE;
                if(j>=coins[i]){
                    take = 1+curr[j-coins[i]];
                }
                curr[j] = Math.min(take, notTake);
            }
            prev = curr;
        }

        long ans = prev[amount];
        if(ans==Integer.MAX_VALUE) return -1;
        return (int)ans;
    }
}