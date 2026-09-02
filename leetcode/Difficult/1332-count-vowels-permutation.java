// 1332. Count Vowels Permutation
// https://leetcode.com/problems/count-vowels-permutation/
// Difficulty: Hard

class Solution {
    public int countVowelPermutation(int n) {
        int mod = 1000000007;
        int[][] dp = new int[2][5];
        for(int i=0; i<5; i++) dp[0][i] = 1;
        for(int i=1; i<n; i++) {
            dp[1][0] = (((dp[0][1] + dp[0][2]) % mod) + dp[0][4]) % mod;
            dp[1][1] = (dp[0][0] + dp[0][2]) % mod;
            dp[1][2] = (dp[0][1] + dp[0][3]) % mod;
            dp[1][3] = (dp[0][2]) % mod;
            dp[1][4] = (dp[0][2] + dp[0][3]) % mod;
            var tmp = dp[0];
            dp[0] = dp[1];
            dp[1] = tmp;
        }
        int ans = 0;
        for(int i=0; i<5; i++) {
            ans = (ans + dp[0][i]) % mod;
        }
        return ans;
    }
}
