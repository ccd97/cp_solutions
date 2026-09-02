// 7. Reverse Integer
// https://leetcode.com/problems/reverse-integer/
// Difficulty: Medium

class Solution {
    public int reverse(int x) {
        int y = x;
        boolean isNegative = (y < 0);
        if(isNegative) y *= -1;
        int ans = 0;
        while(y > 0) {
            if(ans > Integer.MAX_VALUE/10 || (ans == Integer.MAX_VALUE/10 && y%10 > 7)) return 0;
            ans *= 10;
            ans += y%10;
            y /= 10;
        }
        if(isNegative) ans *= -1;
        return ans;
    }
}
