// 911. Profitable Schemes
// https://leetcode.com/problems/profitable-schemes/
// Difficulty: Hard

class Solution {

    int MOD = 1_000_000_007;
    int[][][] dp;

    public int solve(int n, int minProfit, int[] group, int[] profit, int curr) {
        if(curr == group.length) {
            if(minProfit <= 0) return 1;
            else return 0;
        }

        int p = Math.max(0, minProfit);

        if(dp[n][p][curr] != -1) return dp[n][p][curr];

        int result = solve(n, minProfit, group, profit, curr+1);
        if(n >= group[curr])
            result = (result + solve(n-group[curr], minProfit-profit[curr], group, profit, curr+1)) % MOD;

        dp[n][p][curr] = result;
        return result;
    }

    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        dp = new int[n+1][minProfit+1][group.length];
        for(int i=0; i<n+1; i++) {
            for(int j=0; j<minProfit+1; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }
        return solve(n, minProfit, group, profit, 0);
    }
}
