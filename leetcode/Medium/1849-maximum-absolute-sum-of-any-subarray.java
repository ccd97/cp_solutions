// 1849. Maximum Absolute Sum of Any Subarray
// https://leetcode.com/problems/maximum-absolute-sum-of-any-subarray/
// Difficulty: Medium

class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int mxSum = 0, mnSum = 0;
        int csum1 = 0, csum2 = 0;
        for(int i=0; i<nums.length; i++) {
            if(csum1 + nums[i] > 0) {
                csum1 += nums[i];
                mxSum = Math.max(csum1, mxSum);
            }
            else {
                csum1 = 0;
            }
            if(csum2 + nums[i] < 0) {
                csum2 += nums[i];
                mnSum = Math.min(csum2, mnSum);
            }
            else {
                csum2 = 0;
            }
        }
        return Math.max(Math.abs(mxSum), Math.abs(mnSum));
    }
}
