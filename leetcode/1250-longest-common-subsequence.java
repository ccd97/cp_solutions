// 1250. Longest Common Subsequence
// https://leetcode.com/problems/longest-common-subsequence/
// Difficulty: Medium

class Solution {

    String text1, text2;
    int dp[][];

    public int solve(int t1, int t2) {
        if(t1 >= text1.length() || t2 >= text2.length()) return 0;
        if(dp[t1][t2] != -1) return dp[t1][t2];
        int ans;
        if(text1.charAt(t1) == text2.charAt(t2)) {
            ans = 1 + solve(t1+1, t2+1);
        }
        else {
            ans = Math.max(solve(t1+1, t2), solve(t1, t2+1));
        }
        dp[t1][t2] = ans;
        return ans;
    }

    public int longestCommonSubsequence(String _text1, String _text2) {
        text1 = _text1;
        text2 = _text2;
        dp = new int[text1.length()+1][text2.length()+1];
        for(var dpr : dp) Arrays.fill(dpr, -1);
        return solve(0, 0);
    }
}
