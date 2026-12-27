class Solution {
    int n;
    private int solve(int i, int j, List<List<Integer>> triangle, int dp[][]){
        if(i==n-1) return triangle.get(i).get(j);
        if(dp[i][j]!=-1) return dp[i][j];
        int right = solve(i+1, j+1, triangle, dp);
        int down = solve(i+1, j, triangle, dp);
        return dp[i][j] = Math.min(down, right)+triangle.get(i).get(j);
    }
    public int minimumTotal(List<List<Integer>> triangle) {
        n = triangle.size();
        int dp[][] = new int[n][n];

        for(int i = 0; i<n; i++){
            dp[n-1][i] = triangle.get(n-1).get(i);
        
        }
        for(int i = n-2; i>=0; i--){
            for(int j = 0; j<=i; j++){
                int right = dp[i+1][j+1];
                int down = dp[i+1][j];
                dp[i][j] = Math.min(down, right)+triangle.get(i).get(j);
            }
        }

        return dp[0][0];
        // for(int i = 0; i<n; i++){
        //     Arrays.fill(dp[i], -1);
        // }
        // return solve(0, 0, triangle, dp);
    }
}