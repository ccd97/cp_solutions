// 221. Maximal Square
// https://leetcode.com/problems/maximal-square/
// Difficulty: Medium

class Solution {
public:
    int maximalSquare(vector<vector<char>>& matrix) {
        int m = matrix.size();
        int n = matrix[0].size();
        vector<vector<int>> dp(m, vector<int>(n));
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                dp[i][j] = matrix[i][j] - '0';
            }
        }
        int mwidth = 0;
        for(int i=m-1; i>=0; i--) {
            for(int j=n-1; j>=0; j--) {
                if(i+1 < m && j+1 < n && dp[i][j] == 1) {
                    dp[i][j] = dp[i][j] + min(dp[i+1][j], min(dp[i][j+1], dp[i+1][j+1]));
                }
                mwidth = max(mwidth, dp[i][j]);
            }
        }
        return mwidth*mwidth;
    }
};
