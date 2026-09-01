// 2058. Concatenation of Array
// https://leetcode.com/problems/concatenation-of-array/
// Difficulty: Easy

class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] ans = new int[2*nums.length];
        for(int i=0; i<nums.length; i++) {
            ans[i] = nums[i];
            ans[nums.length+i] = nums[i];
        }
        return ans;
    }
}
