// 2193. Count Fertile Pyramids in a Land
// https://leetcode.com/problems/count-fertile-pyramids-in-a-land/
// Difficulty: Hard

class Solution {
public:
    int countPyramids(vector<vector<int>>& grid) {
        int m = grid.size();
        int n = grid[0].size();
        vector<vector<int>> dp1(m, vector<int>(n, 0));
        vector<vector<int>> dp2(m, vector<int>(n, 0));
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if(i-1 >= 0 && j+1 < n && j-1>=0
                        && grid[i][j] == 1 && grid[i-1][j] == 1
                        && grid[i-1][j+1] == 1 && grid[i-1][j-1] == 1) {
                    dp1[i][j] = 1;
                }
                if(i+1 < m && j+1 < n && j-1>=0
                        && grid[i][j] == 1 && grid[i+1][j-1] == 1
                        && grid[i+1][j] == 1 && grid[i+1][j+1] == 1) {
                    dp2[i][j] = 1;
                }
            }
        }
        int ans = 0;
        for(int i=m-1; i>=0; i--) {
            for(int j=n-1; j>=0; j--) {
                if(i+1 < m && j+1 < n && j-1>=0 && dp2[i][j] == 1) {
                    dp2[i][j] = dp2[i][j] + min(dp2[i+1][j], min(dp2[i+1][j+1], dp2[i+1][j-1]));
                }
                ans += dp2[i][j];
            }
        }
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if(i-1 >= 0 && j+1 < n && j-1>=0  && dp1[i][j] == 1) {
                    dp1[i][j] = dp1[i][j] + min(dp1[i-1][j], min(dp1[i-1][j+1], dp1[i-1][j-1]));
                }
                ans += dp1[i][j];
            }
        }
        return ans;
    }
};
