class Solution {
    int n;
    private int solve(int curr, int row, int[][] grid, int[][] dp){
        if(row==n-1){
            return grid[row][curr];
        }
        if(dp[row][curr]!=-1) return dp[row][curr];
        int min = Integer.MAX_VALUE;
        for(int i=0; i<n; i++){
            if(i!=curr){
                min=Math.min(min, grid[row][curr]+solve(i, row+1, grid, dp));
            }
        }
        return dp[row][curr]= min;
    }
    public int minFallingPathSum(int[][] grid) {
        n=grid.length;
        int dp[][]= new int[n][n];

        for(int j=0; j<n ; j++){
            dp[n-1][j]= grid[n-1][j];
        }

        for(int i=n-2; i>=0; i--){
        
        for(int j=0; j<n; j++){
            int min=Integer.MAX_VALUE;
            for(int k=0; k<n; k++)
            {
            if(k!=j){
            min=Math.min(min, grid[i][j]+dp[i+1][k]);
            }}
            dp[i][j]=min;}}

            int ans = Integer.MAX_VALUE;

        for(int j = 0; j < n; j++) {
            ans = Math.min(ans, dp[0][j]);
        }

        return ans;

        
        
    }
}