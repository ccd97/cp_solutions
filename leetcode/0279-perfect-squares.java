// 279. Perfect Squares
// https://leetcode.com/problems/perfect-squares/
// Difficulty: Medium

class Solution {

    int[] dp;

    public int dp(int rem) {
        if(rem == 0) return 0;

        if(dp[rem] != -1) return dp[rem];

        int res = rem;
        for(int i=100; i>0; i--) {
            if(rem-i*i >= 0) res = Math.min(res, 1 + dp(rem-i*i));
        }

        dp[rem] = res;
        return res;
    }

    public int numSquares(int n) {
        dp = new int[n+1];
        Arrays.fill(dp, -1);
        return dp(n);
    }
}
