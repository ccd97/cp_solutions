// 3496. Minimum Number of Seconds to Make Mountain Height Zero
// https://leetcode.com/problems/minimum-number-of-seconds-to-make-mountain-height-zero/
// Difficulty: Medium

class Solution {

    public long solve(int mountainHeight, int[] workerTimes, long seconds) {
        long height = 0;
        for(var time : workerTimes) {
            //a*(n*(n+1)/2) ≤ b (a=time, b=seconds)
            //floor((-a + √(a² + 8ab))/2a)
            height += Math.floor((-time + Math.sqrt((double)time*time + 8.0*time*seconds))/(2.0*time));
        }
        return height;
    }

    public long minNumberOfSeconds(int mountainHeight, int[] workerTimes) {
        long hi = Long.MAX_VALUE-1, lo = 1;
        long mid, ans = hi;
        while(lo <= hi) {
            mid = lo + (hi-lo)/2;
            long pheight = solve(mountainHeight, workerTimes, mid);
            if(pheight < mountainHeight) {
                lo = mid + 1;
            }
            else {
                ans = mid;
                hi = mid - 1;
            }
        }
        return ans;
    }
}
