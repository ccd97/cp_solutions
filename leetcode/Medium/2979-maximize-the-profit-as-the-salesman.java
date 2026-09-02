// 2979. Maximize the Profit as the Salesman
// https://leetcode.com/problems/maximize-the-profit-as-the-salesman/
// Difficulty: Medium

class Solution {
    int dp[];

    public int findNextCurr(int curr, List<List<Integer>> offers) {
        int mid, lo = curr+1, hi = offers.size();
        while(lo < hi) {
            mid = lo + (hi - lo) / 2;
            if(offers.get(mid).get(0) <= offers.get(curr).get(1)) {
                lo = mid+1;
            }
            else {
                hi = mid;
            }
        }
        return hi;
    }

    public int solve(int curr,  List<List<Integer>> offers) {
        if(curr >= offers.size()) return 0;

        if(dp[curr] != -1) return dp[curr];

        // op1
        int op1 = offers.get(curr).get(2) + solve(findNextCurr(curr, offers), offers);
        // op2
        int op2 = solve(curr+1, offers);

        dp[curr] = Math.max(op1, op2);
        return dp[curr];
    }

    public int maximizeTheProfit(int n, List<List<Integer>> offers) {
        dp = new int[offers.size()+1];
        Arrays.fill(dp, -1);
        offers.sort((var o1, var o2) -> o1.get(0) - o2.get(0));
        return solve(0, offers);
    }
}
