// 1263. Number of Dice Rolls With Target Sum
// https://leetcode.com/problems/number-of-dice-rolls-with-target-sum/
// Difficulty: Medium

/*
 * @lc app=leetcode id=1155 lang=java
 *
 * [1155] Number of Dice Rolls With Target Sum
 *
 * https://leetcode.com/problems/number-of-dice-rolls-with-target-sum/description/
 *
 * algorithms
 * Medium (62.15%)
 * Likes:    5340
 * Dislikes: 187
 * Total Accepted:    355K
 * Total Submissions: 569.2K
 * Testcase Example:  '1\n6\n3'
 *
 * You have n dice, and each dice has k faces numbered from 1 to k.
 *
 * Given three integers n, k, and target, return the number of possible ways
 * (out of the k^n total ways) to roll the dice, so the sum of the face-up
 * numbers equals target. Since the answer may be too large, return it modulo
 * 10^9 + 7.
 *
 *
 * Example 1:
 *
 *
 * Input: n = 1, k = 6, target = 3
 * Output: 1
 * Explanation: You throw one die with 6 faces.
 * There is only one way to get a sum of 3.
 *
 *
 * Example 2:
 *
 *
 * Input: n = 2, k = 6, target = 7
 * Output: 6
 * Explanation: You throw two dice, each with 6 faces.
 * There are 6 ways to get a sum of 7: 1+6, 2+5, 3+4, 4+3, 5+2, 6+1.
 *
 *
 * Example 3:
 *
 *
 * Input: n = 30, k = 30, target = 500
 * Output: 222616187
 * Explanation: The answer must be returned modulo 10^9 + 7.
 *
 *
 *
 * Constraints:
 *
 *
 * 1 <= n, k <= 30
 * 1 <= target <= 1000
 *
 *
 */

// @lc code=start
class Solution {

    int MOD = 1_000_000_007;
    int dp[][];


    int solve(int n, int k, int target) {
        if(n == 0) {
            if(target == 0) return 1;
            else return 0;
        }

        if(dp[n][target] != -1) return dp[n][target];

        int ans = 0;
        for(int i=1; i<=k; i++) {
            if(target - i >= 0) ans = (ans + solve(n-1, k, target - i)) % MOD;
        }

        dp[n][target] = ans;
        return ans;
    }

    public int numRollsToTarget(int n, int k, int target) {
        dp = new int[n+1][target+1];
        for(int i=0; i<=n; i++) {
            Arrays.fill(dp[i], -1);
        }
        return solve(n, k, target);
    }
}
// @lc code=end
