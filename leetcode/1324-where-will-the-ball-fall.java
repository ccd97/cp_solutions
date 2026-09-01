// 1324. Where Will the Ball Fall
// https://leetcode.com/problems/where-will-the-ball-fall/
// Difficulty: Medium

class Solution {
    public int[] findBall(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[] ans = new int[n];
        for(int i=0; i<n; i++) {
            int start = i;
            for(int j=0; j<m; j++) {
                if(grid[j][start] == 1 && start+1<n && grid[j][start+1] == 1) {
                    start++;
                }
                else if(grid[j][start] == -1 && start-1>=0 && grid[j][start-1] == -1) {
                    start--;
                }
                else {
                    start = -1;
                    break;
                }
            }
            ans[i] = start;
        }
        return ans;
    }
}
