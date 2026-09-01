// 3938. Twisted Mirror Path Count
// https://leetcode.com/problems/twisted-mirror-path-count/
// Difficulty: Medium

class Solution {

    int MOD = 1000000007;
    int m, n;
    int dp[][];

    public int solve(int[][] grid, int i, int j) {
        if(i == m-1 && j == n-1) return 1;
        if(i >= m || j >= n) return 0;

        if(dp[i][j] != -1) return dp[i][j];

        long op1 = 0, op2 = 0;

        // op1 - move right
        int r1 = i, c1 = j + 1; boolean t1 = true;
        while (r1 < m && c1 < n && grid[r1][c1] == 1) {
            if(t1) r1++;
            else c1++;
            t1 = !t1;
        }
        if (r1 < m && c1 < n) op1 = solve(grid, r1, c1);

        // op2 - move down
        int r2 = i + 1, c2 = j; boolean t2 = false;
        while (r2 < m && c2 < n && grid[r2][c2] == 1) {
            if(t2) r2++;
            else c2++;
            t2 = !t2;
        }
        if (r2 < m && c2 < n) op2 = solve(grid, r2, c2);

        return dp[i][j] = (int) ((op1 + op2) % MOD);
    }

    public int uniquePaths(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        dp = new int[m+1][n+1];
        for(var arr : dp) {
            Arrays.fill(arr, -1);
        }
        return solve(grid, 0, 0);
    }
}
