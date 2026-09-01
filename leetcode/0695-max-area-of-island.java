// 695. Max Area of Island
// https://leetcode.com/problems/max-area-of-island/
// Difficulty: Medium

class Solution {

    int[][] dir = {{-1,0}, {0,-1}, {1,0}, {0,1}};

    int dfs(int[][] grid, int i, int j) {
        grid[i][j] = 0;
        int result = 1;
        for(var d : dir) {
            if(i+d[0] < 0 || i+d[0] >= grid.length || j+d[1] < 0 || j+d[1] >= grid[0].length) continue;
            if(grid[i+d[0]][j+d[1]] == 1) result += dfs(grid, i+d[0], j+d[1]);
        }
        return result;
    }

    public int maxAreaOfIsland(int[][] grid) {
        int result = 0;
        int m = grid.length;
        int n = grid[0].length;
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if(grid[i][j] == 1) result = Math.max(result, dfs(grid, i, j));
            }
        }
        return result;
    }
}
