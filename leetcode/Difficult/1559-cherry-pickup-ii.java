// 1559. Cherry Pickup II
// https://leetcode.com/problems/cherry-pickup-ii/
// Difficulty: Hard

class Solution {

    HashMap<String, Integer> dp = new HashMap<>();

    int[][] directions = new int[][]{{1,-1},{1,0},{1,1},{0,-1},{0,0},{0,1},{-1,-1},{-1,0},{-1,1}};

    int solve(int[][] grid, int p1, int p2, int c) {
        String dpKey = p1+","+p2+","+c;
        if(p1 == p2 || c >= grid.length) return 0;
        if(p1 >= grid[0].length || p1 < 0 || p2 >= grid[0].length || p2 < 0) return 0;
        if(dp.containsKey(dpKey)) return dp.get(dpKey);
        int ans = Integer.MIN_VALUE;
        for(var d : directions) {
            ans = Math.max(ans, grid[c][p1] + grid[c][p2] + solve(grid, p1+d[0], p2+d[1], c+1));
        }
        dp.put(dpKey, ans);
        return ans;
    }

    public int cherryPickup(int[][] grid) {
        return solve(grid, 0, grid[0].length-1, 0);
    }
}
