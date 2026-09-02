// 2342. Minimum Average Difference
// https://leetcode.com/problems/minimum-average-difference/
// Difficulty: Medium

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        if(n == 1)
            return 0;
        long[] csum = new long[n+1];
        csum[0] = 0;
        for(int i=0; i<n; i++) {
            csum[i+1] = csum[i] + nums[i];
        }
        long mnVal = Long.MAX_VALUE, diff;
        int mnIdx = -1;
        for(int i=0; i<n; i++) {
            diff = Math.abs((csum[i+1]-csum[0])/(i+1) - ((i!=n-1)?((csum[n]-csum[i+1])/(n-1-i)):0));
            if(diff < mnVal) {
                mnVal = diff;
                mnIdx = i;
            }
        }
        return mnIdx;
    }
}
