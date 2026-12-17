class Solution {
    int m;
    int n;
    private int solve(int i, int j, int[][] matrix, int dp[][]){
        if(j<0||j>=n)return Integer.MAX_VALUE;
        if(i==0) return matrix[0][j];
        if(dp[i][j]!=-1) return dp[i][j];
        int up = solve(i-1, j, matrix, dp);
        int left = solve(i-1, j-1, matrix, dp);
        int right = solve(i-1, j+1, matrix, dp);
        int min = Math.min(up, Math.min(left, right));
        if(min == Integer.MAX_VALUE) return min;
        return dp[i][j] = matrix[i][j] + min; 
    }
    public int minFallingPathSum(int[][] matrix) {
        m = matrix.length;
        n = matrix[0].length;
        int min = Integer.MAX_VALUE;
        int dp[] = new int[n];

        for(int j = 0; j<n; j++){
            dp[j] = matrix[0][j];
        }

        for(int i = 1; i<m; i++){
            int curr[] = new int[n];
            for(int j = 0; j<n; j++){
                int up = matrix[i][j]+dp[j];
                int left = Integer.MAX_VALUE;
                if(j>0) left=matrix[i][j]+dp[j-1];
                int right = Integer.MAX_VALUE;
                if(j<n-1) right=matrix[i][j]+dp[j+1];
                curr[j] = Math.min(up, Math.min(left, right));
            }
            dp = curr;
        }
        int ans = Integer.MAX_VALUE;

        for(int j = 0; j<n; j++){
            ans = Math.min(ans, dp[j]);
        }

        return ans;

    }
}