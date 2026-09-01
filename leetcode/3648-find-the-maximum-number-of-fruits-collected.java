// 3648. Find the Maximum Number of Fruits Collected
// https://leetcode.com/problems/find-the-maximum-number-of-fruits-collected/
// Difficulty: Hard

class Solution {

    int dp[][];
    int n;

    int[] dir = new int[]{1,0,-1};

    int dfs(int[][] fruits, int currx, int curry, boolean isX) {
        if(isX && currx == n-1 && curry != n-1 || !isX && currx != n-1 && curry == n-1) return Integer.MIN_VALUE;
        if(currx == n-1 && curry == n-1) return 0;
        if(dp[currx][curry] != -1) return dp[currx][curry];
        int ans = Integer.MIN_VALUE;
        for(var d : dir) {
            int newX = isX ? currx+1 : currx + d;
            int newY = isX ? curry+d : curry + 1;
            if(newX >= n || newX < 0 || newY >= n || newY < 0) continue;
            ans = Math.max(ans, fruits[currx][curry] + dfs(fruits, newX, newY, isX));
        }
        dp[currx][curry] = ans;
        return ans;
    }

    public int maxCollectedFruits(int[][] fruits) {
        n = fruits.length;
        dp = new int[n+1][n+1];
        int ans = 0;
        for(int i=0; i<fruits.length; i++) {
            ans += fruits[i][i];
            fruits[i][i] = 0;
        }
        for(int i=0; i<=n; i++) Arrays.fill(dp[i], -1);
        ans += dfs(fruits, 0, n-1, true);
        for(int i=0; i<=n; i++) Arrays.fill(dp[i], -1);
        ans += dfs(fruits, n-1, 0, false);
        return ans;
    }
}
