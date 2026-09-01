// 200. Number of Islands
// https://leetcode.com/problems/number-of-islands/
// Difficulty: Medium

class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int ans = 0;
        int[][] directions = {{1,0}, {0,1}, {-1,0}, {0,-1}};
        Queue<int[]> queue = new LinkedList<>();
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if(grid[i][j] == '0') continue;
                queue.add(new int[]{i,j});
                grid[i][j] = '0';
                while(!queue.isEmpty()) {
                    var qt = queue.remove();
                    for(var d : directions) {
                        int x = qt[0] + d[0], y = qt[1] + d[1];
                        if(x >= 0 && y >= 0 && x < m && y < n && grid[x][y] == '1') {
                            queue.add(new int[]{x,y});
                            grid[x][y] = '0';
                        }
                    }
                }
                ans++;
            }
        }
        return ans;
    }
}
