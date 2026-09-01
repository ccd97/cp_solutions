// 576. Out of Boundary Paths
// https://leetcode.com/problems/out-of-boundary-paths/
// Difficulty: Medium

class Solution {

    int[][] dir = {{1,0}, {0,1}, {-1,0}, {0,-1}};
    int MOD = 1000000007;
    int dp[][][];

    int solve(int m, int n, int maxMove, int currx, int curry) {
        if(currx < 0 || curry < 0 || currx >= m || curry >= n) return 1;
        if(maxMove <= 0) return 0;
        if(dp[currx][curry][maxMove] != -1) return dp[currx][curry][maxMove];
        int ans = 0;
        for(var d : dir) {
            ans = (ans + solve(m, n, maxMove - 1, currx + d[0], curry + d[1])) % MOD;
        }
        dp[currx][curry][maxMove] = ans;
        return ans;
    }

    public int findPaths(int m, int n, int maxMove, int startRow, int startColumn) {
        dp = new int[m+1][n+1][maxMove+1];
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }
        return solve(m, n, maxMove, startRow, startColumn);
    }
}
