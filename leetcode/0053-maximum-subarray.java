// 53. Maximum Subarray
// https://leetcode.com/problems/maximum-subarray/
// Difficulty: Medium

class Solution {
    public int maxSubArray(int[] nums) {
        int currSum = nums[0];
        int mxSum = nums[0];
        for(int i=1; i<nums.length; i++) {
            currSum = Math.max(nums[i], currSum + nums[i]);
            mxSum = Math.max(mxSum, currSum);
        }
        return mxSum;
    }
}
