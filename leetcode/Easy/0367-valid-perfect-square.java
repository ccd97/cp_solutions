// 367. Valid Perfect Square
// https://leetcode.com/problems/valid-perfect-square/
// Difficulty: Easy

class Solution {
    public boolean isPerfectSquare(int num) {
        int lo = 1, hi = 46340, mid;
        while (lo <= hi) {
            mid = lo + (hi - lo) / 2;
            int val = mid * mid;
            if(val == num) return true;
            else if(val < num) lo = mid+1;
            else hi = mid-1;
        }
        return false;
    }
}
