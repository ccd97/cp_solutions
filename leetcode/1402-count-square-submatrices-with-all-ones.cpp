// 1402. Count Square Submatrices with All Ones
// https://leetcode.com/problems/count-square-submatrices-with-all-ones/
// Difficulty: Medium

class Solution {
public:
    int countSquares(vector<vector<int>>& matrix) {
        int m = matrix.size();
        int n = matrix[0].size();
        vector<vector<int>> dp(m, vector<int>(n));
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                dp[i][j] = matrix[i][j];
            }
        }
        int nos = 0;
        for(int i=m-1; i>=0; i--) {
            for(int j=n-1; j>=0; j--) {
                if(i+1 < m && j+1 < n && dp[i][j] == 1) {
                    dp[i][j] = dp[i][j] + min(dp[i+1][j], min(dp[i][j+1], dp[i+1][j+1]));
                }
                nos += dp[i][j];
            }
        }
        return nos;
    }
};
