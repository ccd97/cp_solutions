// 322. Coin Change
// https://leetcode.com/problems/coin-change/
// Difficulty: Medium

class Solution {

    private int dp[][];

    public int solve(int[] coins, int amount, int idx) {
        if(amount == 0) return 0;
        if(amount < 0 || idx >= coins.length) return Integer.MAX_VALUE-1;
        if(dp[idx][amount] != -1) return dp[idx][amount];
        int take = 1 + solve(coins, amount-coins[idx], idx);
        int notTake = solve(coins, amount, idx+1);
        dp[idx][amount] = Math.min(take, notTake);
        return dp[idx][amount];
    }

    public int coinChange(int[] coins, int amount) {
        dp = new int[coins.length+1][amount+1];
        for (var row: dp) Arrays.fill(row, -1);
        int result = solve(coins, amount, 0);
        return result == Integer.MAX_VALUE - 1 ? -1 : result;
    }
}
