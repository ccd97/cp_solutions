// 213. House Robber II
// https://leetcode.com/problems/house-robber-ii/
// Difficulty: Medium

class Solution {

    int[] nums;

    int dp[][][];

    int solve(int pos, boolean first, boolean last) {

        if(pos == nums.length) return 0;

        if(dp[first?1:0][last?1:0][pos] != -1) return dp[first?1:0][last?1:0][pos];

        // take
        int op1 = 0;
        if(!last && !(first && pos == nums.length-1)) {
            op1 = nums[pos] + solve(pos+1, first || pos==0, true);
        }

        //not take
        int op2 = solve(pos+1, first, false);

        int ans = Math.max(op1, op2);

        dp[first?1:0][last?1:0][pos] = ans;
        return ans;

    }

    public int rob(int[] _nums) {
        nums = _nums;
        dp = new int[2][2][nums.length+1];
        Arrays.fill(dp[0][0], -1);
        Arrays.fill(dp[0][1], -1);
        Arrays.fill(dp[1][0], -1);
        Arrays.fill(dp[1][1], -1);
        return solve(0, false, false);
    }
}
