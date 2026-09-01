// 2193. Count Fertile Pyramids in a Land
// https://leetcode.com/problems/count-fertile-pyramids-in-a-land/
// Difficulty: Hard

class Solution {

    int dp[][][];

    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        dp = new int[m][n][2];

        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                dp[i][j][0] = grid[i][j];
                dp[i][j][1] = grid[i][j];
            }
        }

        for(int i=m-2; i>=0; i--) {
            for(int j=1; j<n-1; j++){
                if(grid[i][j] == 0) continue;
                int mn = Math.min(dp[i+1][j-1][0], Math.min(dp[i+1][j][0], dp[i+1][j+1][0]));
                if(mn != 0) dp[i][j][0] = mn+1;
            }
        }

        for(int i=1; i<m; i++) {
            for(int j=1; j<n-1; j++){
                if(grid[i][j] == 0) continue;
                int mn = Math.min(dp[i-1][j-1][1], Math.min(dp[i-1][j][1], dp[i-1][j+1][1]));
                if(mn != 0) dp[i][j][1] = mn+1;
            }
        }

        int ans = 0;
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if (dp[i][j][0] > 1) ans += (dp[i][j][0] - 1);
                if (dp[i][j][1] > 1) ans += (dp[i][j][1] - 1);
            }
        }

        return ans;
    }
}
