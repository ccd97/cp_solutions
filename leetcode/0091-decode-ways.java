// 91. Decode Ways
// https://leetcode.com/problems/decode-ways/
// Difficulty: Medium

class Solution {

    int dp[];

    public int solve(String s, int idx) {
        if(idx == s.length()) return 1;
        if(dp[idx] != -1) return dp[idx];
        int ans = 0;
        if(s.charAt(idx) != '0') ans += solve(s, idx+1);
        if(idx+1 < s.length() && (s.charAt(idx) == '1' || (s.charAt(idx) == '2' && s.charAt(idx+1) <= '6'))) ans += solve(s, idx+2);
        dp[idx] = ans;
        return ans;
    }

    public int numDecodings(String s) {
        dp = new int[s.length()+1];
        Arrays.fill(dp, -1);
        return solve(s, 0);
    }
}
