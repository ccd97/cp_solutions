// 1121. Partition Array for Maximum Sum
// https://leetcode.com/problems/partition-array-for-maximum-sum/
// Difficulty: Medium

class Solution {
public:
    int dp[501][501];
    int maxSumAfterPartitioning(vector<int>& arr, int k) {
        for(int i=0; i<501; i++)
            for(int j=0; j<501; j++)
                dp[i][j] = -1;

        int sz = arr.size();
        return solve(arr, 0, sz-1, k);
    }

    int solve(vector<int>& arr, int s, int e, int k) {
        if(dp[s][e] == -1) {
            if(s == e) {
                dp[s][e] = arr[s];
            }
            else if(e-s < k) {
                int mx = 0;
                for(int i=s; i<e+1; i++) {
                    mx = max(mx, arr[i]);
                }
                dp[s][e] = (e-s+1) * mx;
            }
            else {
                int mx = 0;
                for(int i=s; i<e; i++) {
                    mx = max(mx, solve(arr, s, i, k) + solve(arr, i+1, e, k));
                }
                dp[s][e] = mx;
            }
        }
        return dp[s][e];
    }
};
