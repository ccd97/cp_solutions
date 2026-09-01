// 2035. Count Sub Islands
// https://leetcode.com/problems/count-sub-islands/
// Difficulty: Medium

class Solution {
    int m, n;
    boolean[][] vis;
    int[][] dir = new int[][]{{1,0},{0,1},{-1,0},{0,-1}};

    boolean dfs(int[][] grid1, int[][] grid2, int i, int j) {
        vis[i][j] = true;
        boolean ans = (grid1[i][j] == 1);
        for(var d : dir) {
            int x = i + d[0];
            int y = j + d[1];
            if(x < 0 || y < 0 || x >= m || y >= n) continue;
            if(grid2[x][y] == 1 && !vis[x][y]) ans &= dfs(grid1, grid2, x, y);
        }
        return ans;
    }

    public int countSubIslands(int[][] grid1, int[][] grid2) {
        m = grid2.length;
        n = grid2[0].length;
        vis = new boolean[m][n];
        int ans = 0;
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if(grid2[i][j] == 1 && !vis[i][j]) {
                    if(dfs(grid1, grid2, i, j)) {
                        ans++;
                    }
                }
            }
        }
        return ans;
    }
}
