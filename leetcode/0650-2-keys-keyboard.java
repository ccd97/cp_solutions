// 650. 2 Keys Keyboard
// https://leetcode.com/problems/2-keys-keyboard/
// Difficulty: Medium

class Solution {

    HashMap<String, Integer> dp = new HashMap<>();

    int solve(int n, int screen, int copied) {
        if(screen == n) return 0;
        if(screen > n) return 10000;

        String dpKey = screen + ":" + copied;

        if(dp.containsKey(dpKey))
            return dp.get(dpKey);

        int op1 = 10000, op2 = 10000;
        // op1
        if(copied != 0) {
            op1 = 1 + solve(n, screen + copied, copied);
        }
        // op2
        if(screen != copied) {
            op2 = 1 + solve(n, screen, screen);
        }

        int res = Math.min(op1, op2);
        dp.put(dpKey, res);
        return res;
    }

    public int minSteps(int n) {
        return solve(n, 1, 0);
    }
}
