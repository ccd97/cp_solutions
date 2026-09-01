// 3461. Find the Minimum Area to Cover All Ones I
// https://leetcode.com/problems/find-the-minimum-area-to-cover-all-ones-i/
// Difficulty: Medium

class Solution {
    public int minimumArea(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int top = 0, bottom = 0, left = 0, right = 0;
        for(int i=0; i<m; i++) {
            int sum = 0;
            for(int j=0; j<n; j++) sum += grid[i][j];
            if(sum > 0) break;
            else top++;
        }
        for(int i=m-1; i>=0; i--) {
            int sum = 0;
            for(int j=0; j<n; j++) sum += grid[i][j];
            if(sum > 0) break;
            else bottom++;
        }
        for(int j=0; j<n; j++) {
            int sum = 0;
            for(int i=0; i<m; i++) sum += grid[i][j];
            if(sum > 0) break;
            else left++;
        }
        for(int j=n-1; j>=0; j--) {
            int sum = 0;
            for(int i=0; i<m; i++) sum += grid[i][j];
            if(sum > 0) break;
            else right++;
        }
        return (m-top-bottom)*(n-left-right);
    }
}
