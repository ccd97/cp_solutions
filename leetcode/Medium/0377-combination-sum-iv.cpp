// 377. Combination Sum IV
// https://leetcode.com/problems/combination-sum-iv/
// Difficulty: Medium

class Solution {
public:

    int dp[1001];

    int solve(vector<int>& nums, int target) {
        if(target == 0) return 1;
        int ans = 0;
        for(int n : nums) {
            if(target - n < 0)
                continue;
            if(dp[target - n] == -1)
                dp[target - n] = solve(nums, target - n);
            ans += dp[target - n];
        }
        return ans;
    }

    int combinationSum4(vector<int>& nums, int target) {
        for(int i=0; i<1001; i++) {
            dp[i] = -1;
        }
        return solve(nums, target);
    }
};
