// 4122. Final Element After Subarray Deletions
// https://leetcode.com/problems/final-element-after-subarray-deletions/
// Difficulty: Medium

class Solution {
    public int finalElement(int[] nums) {
        return Math.max(nums[0], nums[nums.length-1]);
    }
}
