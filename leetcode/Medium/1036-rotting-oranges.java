// 1036. Rotting Oranges
// https://leetcode.com/problems/rotting-oranges/
// Difficulty: Medium

class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int tnr = 0, tr = 0, tar = 0;
        Queue<Pair<Integer,Integer>> queue = new LinkedList<>();
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if(grid[i][j] == 2) {
                    tr++;
                    queue.add(new Pair(i,j));
                }
                if(grid[i][j] == 1) {
                    tnr++;
                }
            }
        }
        int days = 0;
        while(!queue.isEmpty()) {
            tar++;
            var qe = queue.remove();
            var x = qe.getKey();
            var y = qe.getValue();
            if(x+1 < m && grid[x+1][y] == 1) {
                queue.add(new Pair(x+1,y));
                grid[x+1][y] = grid[x][y] + 1;
                days = grid[x][y] - 1;
            }
            if(y+1 < n && grid[x][y+1] == 1) {
                queue.add(new Pair(x,y+1));
                grid[x][y+1] = grid[x][y] + 1;
                days = grid[x][y] - 1;
            }
            if(x-1 >= 0 && grid[x-1][y] == 1) {
                queue.add(new Pair(x-1,y));
                grid[x-1][y] = grid[x][y] + 1;
                days = grid[x][y] - 1;
            }
            if(y-1 >= 0 && grid[x][y-1] == 1) {
                queue.add(new Pair(x,y-1));
                grid[x][y-1] = grid[x][y] + 1;
                days = grid[x][y] - 1;
            }
        }
        if(tar == tnr + tr) return days;
        else return -1;
    }
}
