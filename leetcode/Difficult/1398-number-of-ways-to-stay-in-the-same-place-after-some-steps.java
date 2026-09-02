// 1398. Number of Ways to Stay in the Same Place After Some Steps
// https://leetcode.com/problems/number-of-ways-to-stay-in-the-same-place-after-some-steps/
// Difficulty: Hard

class Solution {

    int MOD = 1000000007;

    int dp[][];

    public int solve(int size, int curr, int steps) {
        if(steps == 0) return (curr == 0) ? 1 : 0;

        if(dp[curr][steps] != -1) return dp[curr][steps];

        int op1 = 0, op2 = 0, op3 = 0;
        if(curr-1 >= 0) op1 = solve(size, curr-1, steps-1);
        if(curr+1 < size) op2 = solve(size, curr+1, steps-1);
        op3 = solve(size, curr, steps-1);

        dp[curr][steps] = ((op1 + op2)%MOD + op3)%MOD;
        return dp[curr][steps];

    }

    public int numWays(int steps, int arrLen) {
        dp = new int[steps+2][steps+1];
        for(int i=0; i<=steps+1; i++) {
            Arrays.fill(dp[i], -1);
        }
        return solve(arrLen, 0, steps);
    }
}
