// 516. Longest Palindromic Subsequence
// https://leetcode.com/problems/longest-palindromic-subsequence/
// Difficulty: Medium

class Solution {

    int dp[][];

    public int solve(String s, int l, int r) {
        if(l == r) return 1;
        if(l > r) return 0;

        if(dp[l][r] != -1) return dp[l][r];

        int res = Math.max(solve(s, l+1, r), solve(s, l, r-1));

        if(s.charAt(l) == s.charAt(r)) {
            res = Math.max(res, 2 + solve(s, l+1, r-1));
        }

        dp[l][r] = res;
        return res;
    }

    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        dp = new int[n+1][n+1];
        for(var subdp : dp) {
            Arrays.fill(subdp, -1);
        }
        return solve(s, 0, s.length()-1);
    }
}
