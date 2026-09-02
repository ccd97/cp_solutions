// 3778. Transform Array by Parity
// https://leetcode.com/problems/transform-array-by-parity/
// Difficulty: Easy

class Solution {
    public int[] transformArray(int[] nums) {
        int[] ans = new int[nums.length];
        int r = nums.length-1;
        for(int i=0; i<nums.length; i++) {
            if(nums[i]%2==1) ans[r--]++;
        }
        return ans;
    }
}
