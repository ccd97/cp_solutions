// 188. Best Time to Buy and Sell Stock IV
// https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/
// Difficulty: Hard

class Solution {

    int n;

    int dp[][];

    int solve(int[] prices, int curr, int rem) {
        if(curr >= n || rem <= 0) return 0;

        if(dp[curr][rem] != -1) return dp[curr][rem];

        int ans = 0;

        for(int i=curr+1; i<n; i++) {
            ans = Math.max(ans, Math.max(prices[i]-prices[curr] + solve(prices, i+1, rem-1), solve(prices, curr+1, rem)));
        }

        dp[curr][rem] = ans;
        return ans;
    }

    public int maxProfit(int k, int[] prices) {
        n = prices.length;
        dp = new int[n+1][k+1];
        for(int i=0; i<=n; i++) {
            Arrays.fill(dp[i], -1);
        }
        return solve(prices, 0, k);
    }
}
