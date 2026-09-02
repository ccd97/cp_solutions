// 1583. Paint House III
// https://leetcode.com/problems/paint-house-iii/
// Difficulty: Hard

class Solution {
    final int INF = 1_000_000_000;
    int[] houses;
    int[][] cost;
    int target;
    int m, n;
    HashMap<String, Integer> dp = new HashMap<>();

    int solve(int idx, int prevColor, int nhood) {
        if(nhood == target && idx == m) return 0;
        if(nhood > target || idx >= m) return INF;
        String dpKey = idx + "," + prevColor + "," + nhood;
        if(dp.containsKey(dpKey)) return dp.get(dpKey);
        if(houses[idx] != 0) return solve(idx+1, houses[idx]-1, prevColor == houses[idx]-1 ? nhood:nhood+1);
        int ans = INF;
        for(int i=0; i<n; i++) {
            ans = Math.min(ans, cost[idx][i] + solve(idx+1, i, prevColor == i ? nhood : nhood+1));
        }
        dp.put(dpKey, ans);
        return ans;
    }

    public int minCost(int[] _houses, int[][] _cost, int _m, int _n, int _target) {
        houses = _houses;
        cost = _cost;
        target = _target;
        m = _m;
        n = _n;
        int result = solve(0, -1, 0);
        return result == INF ? -1 : result;
    }
}
