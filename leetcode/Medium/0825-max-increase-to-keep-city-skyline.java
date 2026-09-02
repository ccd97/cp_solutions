// 825. Max Increase to Keep City Skyline
// https://leetcode.com/problems/max-increase-to-keep-city-skyline/
// Difficulty: Medium

class Solution {
    public int maxIncreaseKeepingSkyline(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[] mr = new int[m], mc = new int[n];
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                mr[i] = Math.max(mr[i], grid[i][j]);
                mc[j] = Math.max(mc[j], grid[i][j]);
            }
        }
        int ans = 0;
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                ans += Math.max(0, Math.min(mr[i], mc[j]) - grid[i][j]);
            }
        }
        return ans;
    }
}
