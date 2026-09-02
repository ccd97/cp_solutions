// 357. Count Numbers with Unique Digits
// https://leetcode.com/problems/count-numbers-with-unique-digits/
// Difficulty: Medium

class Solution {

    int solve(int curr, int state, int n) {
        if(curr >= n) return 0;
        int ans = 1;
        for(int i=0; i<=9; i++) {
            if((state & (1<<i)) == 0) {
                if(curr == -1 && i == 0 && n >= 1) continue;
                ans += solve(curr+1, state | (1<<i), n);
            }
        }
        return ans;
    }

    public int countNumbersWithUniqueDigits(int n) {
        return solve(-1, 0, n);
    }
}
