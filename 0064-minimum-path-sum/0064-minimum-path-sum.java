class Solution {
    private int solve(int i, int j, int[][] grid, int[][] dp){
        if(i==0&&j==0) return grid[i][j];
        if(i<0||j<0) return Integer.MAX_VALUE;
        if(dp[i][j]!=-1) return dp[i][j];
        int up = Integer.MAX_VALUE;
        int left = Integer.MAX_VALUE;
        if(i>0) up = grid[i][j]+solve(i-1, j, grid, dp);
        if(j>0) left = grid[i][j]+solve(i, j-1, grid, dp);
        return dp[i][j] = Math.min(up, left);
    }
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int prev[] = new int[n];

        for(int i = 0; i<m ; i++){
            int temp[] = new int[n];
            for(int j = 0; j<n; j++){
                if(i==0&&j==0){
                     temp[j] = grid[i][j];
                     continue;
                }
                int left = Integer.MAX_VALUE;
                int up = Integer.MAX_VALUE;
                if(i>0) up = grid[i][j]+prev[j];
                if(j>0) left = grid[i][j]+temp[j-1];
                temp[j] = Math.min(up, left);
            }
            prev = temp;
        }
        return prev[n-1];

    }
}