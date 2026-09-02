// 329. Longest Increasing Path in a Matrix
// https://leetcode.com/problems/longest-increasing-path-in-a-matrix/
// Difficulty: Hard

class Solution {

    int m, n;
    int[][] dir = {{1,0}, {0,1}, {-1,0}, {0,-1}};
    int dp[][];


    public int solve(int[][] matrix, int x, int y) {

        if(dp[x][y] != -1) return dp[x][y];

        int result = 0;

        for(var d : dir) {
            int nx = x + d[0], ny = y + d[1];
            if(nx < 0 || nx >= m || ny < 0 || ny >= n || matrix[x][y] >= matrix[nx][ny])
                continue;
            result = Math.max(result, 1 + solve(matrix, nx, ny));
        }

        dp[x][y] = result;

        return result;
    }

    public int longestIncreasingPath(int[][] matrix) {
        m = matrix.length;
        n = matrix[0].length;

        dp = new int[m][n];
        for(int i=0; i<m; i++){
            Arrays.fill(dp[i], -1);
        }

        int ans = 0;

        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                ans = Math.max(ans, solve(matrix, i, j));
            }
        }

        return 1 + ans;

    }
}
