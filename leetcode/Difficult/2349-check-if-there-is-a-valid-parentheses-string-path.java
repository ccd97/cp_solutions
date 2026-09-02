// 2349.  Check if There Is a Valid Parentheses String Path
// https://leetcode.com/problems/check-if-there-is-a-valid-parentheses-string-path/
// Difficulty: Hard

class Solution {
    int[][][] dp;
    int m, n;

    boolean solve(char[][] grid, int i, int j, int bc) {
        if(i >= m || j >= n || bc < 0) return false;
        if(grid[i][j] == '(') bc++;
        if(grid[i][j] == ')') bc--;
        if(i==m-1 && j==n-1) return bc==0;
        if(dp[i][j][bc+1] != -1) return dp[i][j][bc+1]==1;
        boolean ans = solve(grid, i+1, j, bc) || solve(grid, i, j+1, bc);
        dp[i][j][bc+1] = (ans?1:0);
        return ans;
    }

    public boolean hasValidPath(char[][] grid) {
        m = grid.length;
        n = grid[0].length;
        dp = new int[m][n][201];
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++){
                Arrays.fill(dp[i][j], -1);
            }
        }
        if(grid[0][0] != '(' || grid[m-1][n-1] != ')') return false;
        return solve(grid, 0, 0, 0);
    }
}
