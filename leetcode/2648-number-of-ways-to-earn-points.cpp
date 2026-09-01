// 2648. Number of Ways to Earn Points
// https://leetcode.com/problems/number-of-ways-to-earn-points/
// Difficulty: Hard

class Solution {
public:

    long long dp[1001][51][51];
    long long mod = 1000000007;

    long long solve(int target, int idx, int cnt, vector<vector<int>>& types) {
        if (target < 0) return 0;
        if (target == 0) return 1;
        if(dp[target][idx][cnt] != -1) {
            return dp[target][idx][cnt];
        }
        int ans = 0;
        if(idx + 1 < types.size()) {
            ans = (ans + solve(target, idx + 1, types[idx + 1][0], types))%mod;
        }
        if(cnt > 0) {
            ans = (ans + solve(target - types[idx][1], idx, cnt - 1, types))%mod;
        }
        dp[target][idx][cnt] = ans;
        return ans;
    }

    int waysToReachTarget(int target, vector<vector<int>>& types) {
        for(int i=0; i<1001; i++) {
            for(int j=0; j<51; j++) {
                for(int k=0; k<51; k++) {
                    dp[i][j][k] = -1;
                }
            }
        }
        return solve(target, 0, types[0][0], types);
    }
};
