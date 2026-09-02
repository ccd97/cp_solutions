// 198. House Robber
// https://leetcode.com/problems/house-robber/
// Difficulty: Medium

class Solution {
    int[] nums;

    // int solve(int idx, boolean ptaken) {
    //     int ans = 0;
    //     if(idx >= nums.length) return ans;
    //     if(ptaken) ans += solve(idx+1, false);
    //     else ans += Math.max(nums[idx] + solve(idx+1, true), solve(idx+1, false));
    //     return ans;
    // }

    public int rob(int[] _nums) {
        nums = _nums;
        int dp[][] = new int[nums.length+1][2];
        dp[0][1] = nums[0]; dp[0][0] = 0;
        for(int i=1; i<nums.length; i++) {
            dp[i][1] = nums[i] + dp[i-1][0];
            dp[i][0] = Math.max(dp[i-1][0], dp[i-1][1]);
        }
        return Math.max(dp[nums.length-1][0], dp[nums.length-1][1]);
    }
}
