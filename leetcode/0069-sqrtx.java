// 69. Sqrt(x)
// https://leetcode.com/problems/sqrtx/
// Difficulty: Easy

class Solution {
    public int mySqrt(int x) {
        int lo = 0, hi = 1<<16, ans = lo;
        while(lo <= hi) {
            int mid = lo + (hi-lo)/2;
            long sqr = 1l*mid*mid;
            if(sqr == x) return mid;
            else if(sqr < x) {
                ans = mid;
                lo = mid+1;
            }
            else {
                hi = mid-1;
            }
        }
        return ans;
    }
}
