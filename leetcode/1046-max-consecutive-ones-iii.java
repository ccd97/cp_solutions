// 1046. Max Consecutive Ones III
// https://leetcode.com/problems/max-consecutive-ones-iii/
// Difficulty: Medium

class Solution {
    public int longestOnes(int[] nums, int k) {
        int l = 0, ans = 0, zeros = 0;
        for(int r = 0; r < nums.length; r++) {
            if(nums[r] == 0) {
                zeros++;
            }
            while(l <= r && zeros > k) {
                if(nums[l] == 0) {
                    zeros--;
                }
                l++;
            }
            ans = Math.max(ans, r-l+1);
        }
        return ans;
    }
}
