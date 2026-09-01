// 3209. Minimum Number of Coins for Fruits
// https://leetcode.com/problems/minimum-number-of-coins-for-fruits/
// Difficulty: Medium

class Solution {

    int[] dp;

    int solve(int[] prices, int idx) {
        if(idx >= prices.length) return 0;
        if(dp[idx] != -1) return dp[idx];
        int mn = Integer.MAX_VALUE-1;
        for(int i=0; i<=idx+1; i++) {
            mn = Math.min(mn, solve(prices, idx+i+1));
        }
        dp[idx] = prices[idx] + mn;
        return dp[idx];
    }

    public int minimumCoins(int[] prices) {
        dp = new int[prices.length];
        Arrays.fill(dp, -1);
        return solve(prices, 0);
    }
}
