class Solution {
    int n;
    private int solve(int i, int j, List<List<Integer>> triangle, int dp[][]){
        if(i==n-1) return triangle.get(i).get(j);
        if(dp[i][j]!=-1) return dp[i][j];
        int p1 = triangle.get(i).get(j)+solve(i+1, j, triangle, dp);
        int p2 = triangle.get(i).get(j)+solve(i+1, j+1, triangle, dp);
        return dp[i][j]=Math.min(p1, p2);
    }
    public int minimumTotal(List<List<Integer>> triangle) {
        n = triangle.size();
        int front[]=new int[n];
         for(int j = 0; j < n; j++) {
           front[j] = triangle.get(n-1).get(j);
        }
        for(int i=n-2; i>=0; i--){
            int curr[] = new int[n];
            for(int j = 0; j <= i; j++){
                int p1=triangle.get(i).get(j)+front[j];
                int p2=triangle.get(i).get(j)+front[j+1];
               curr[j]=Math.min(p1, p2);
            }
            front=curr;
        }
        return front[0];
    }
}