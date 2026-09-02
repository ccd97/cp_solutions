// 4199. Minimum Prefix Removal to Make Array Strictly Increasing
// https://leetcode.com/problems/minimum-prefix-removal-to-make-array-strictly-increasing/
// Difficulty: Medium

class Solution {
    public int minimumPrefixLength(int[] nums) {
        for(int i=nums.length-1; i>=1; i--) {
            if(nums[i-1] < nums[i])  continue;
            else return i;
        }
        return 0;
    }
}
