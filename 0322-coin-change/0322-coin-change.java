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
        long dp[][] = new long[n][amount+1];

        for(int i = 0; i<=amount; i++){
            if(i%coins[0]==0) dp[0][i] = i/coins[0];
            else dp[0][i] = Integer.MAX_VALUE;
        }

        for(int i = 1; i<n; i++){
            for(int j = 0; j<=amount; j++){
                long notTake = dp[i-1][j];
                long take = Integer.MAX_VALUE;
                if(j>=coins[i]){
                    take = 1+dp[i][j-coins[i]];
                }
                dp[i][j] = Math.min(take, notTake);
            }
        }

        long ans = dp[n-1][amount];
        if(ans==Integer.MAX_VALUE) return -1;
        return (int)ans;
    }
}