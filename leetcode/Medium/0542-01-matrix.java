// 542. 01 Matrix
// https://leetcode.com/problems/01-matrix/
// Difficulty: Medium

class Solution {

    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int max_val = m*n;
        int[][] ans = new int[m][n];
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if(mat[i][j] == 1) ans[i][j] = max_val;
            }
        }
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if(ans[i][j] == 0) continue;
                int val = max_val;
                if(i-1 >= 0) val = Math.min(val, ans[i-1][j]);
                if(j-1 >= 0) val = Math.min(val, ans[i][j-1]);
                ans[i][j] = Math.min(ans[i][j], 1 + val);
            }
        }
        for(int i=m-1; i>=0; i--) {
            for(int j=n-1; j>=0; j--) {
                if(ans[i][j] == 0) continue;
                int val = max_val;
                if(i+1 < m) val = Math.min(val, ans[i+1][j]);
                if(j+1 < n) val = Math.min(val, ans[i][j+1]);
                ans[i][j] = Math.min(ans[i][j], 1 + val);
            }
        }
        return ans;
    }
}
