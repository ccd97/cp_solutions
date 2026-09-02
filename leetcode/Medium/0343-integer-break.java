// 343. Integer Break
// https://leetcode.com/problems/integer-break/
// Difficulty: Medium

class Solution {

    int dp[][];

    int solve(int n, int flag) {

        if(n == 1 || n == 0) return 1;

        if(dp[flag][n] != -1) return dp[flag][n];

        int ans = 1;
        for(int i=1; i<=n; i++) {
            if(flag == 1 && i == n) continue;
            ans = Math.max(ans, i * solve(n-i, 0));
        }

        dp[flag][n] = ans;
        return ans;
    }

    public int integerBreak(int n) {
        dp = new int[2][n+1];
        Arrays.fill(dp[0], -1);
        Arrays.fill(dp[1], -1);
        return solve(n, 1);
    }
}
