// 1111. Minimum Score Triangulation of Polygon
// https://leetcode.com/problems/minimum-score-triangulation-of-polygon/
// Difficulty: Medium

class Solution {

    int dp[][];


    public int solve(int[] values, int start, int end) {
        if(end - start < 2) return 0;

        if(dp[start][end] != 0) return dp[start][end];

        int result = Integer.MAX_VALUE;

        for(int i=start+1; i<end; i++) {
            int val = values[start] * values[end] * values[i];
            result = Math.min(result, val + solve(values, start, i) + solve(values, i, end));
        }

        dp[start][end] = result;
        return result;
    }

    public int minScoreTriangulation(int[] values) {
        int n = values.length;
        dp = new int[n][n];
        return solve(values, 0, values.length-1);
    }
}
