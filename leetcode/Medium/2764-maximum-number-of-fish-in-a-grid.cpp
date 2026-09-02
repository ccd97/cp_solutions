// 2764. Maximum Number of Fish in a Grid
// https://leetcode.com/problems/maximum-number-of-fish-in-a-grid/
// Difficulty: Medium

class Solution {
public:

    int visited[20][20] = {0};
    int m, n;

    int dfs(int i, int j, vector<vector<int>>& grid) {
        if(i >= m || j >= n || i < 0 || j < 0 || visited[i][j] == 1) {
            return 0;
        }
        visited[i][j] = 1;
        if(grid[i][j] == 0) {
            return 0;
        }
        return grid[i][j] + dfs(i+1, j, grid) + dfs(i-1, j, grid) + dfs(i, j+1, grid) + dfs(i, j-1, grid);
    }

    int findMaxFish(vector<vector<int>>& grid) {
        int ans = 0;
        m = grid.size();
        n = grid[0].size();
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if(visited[i][j] == 0) {
                    ans = max(ans, dfs(i, j, grid));
                }
            }
        }
        return ans;
    }
};
