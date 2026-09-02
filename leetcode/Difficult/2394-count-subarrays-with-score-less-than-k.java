// 2394. Count Subarrays With Score Less Than K
// https://leetcode.com/problems/count-subarrays-with-score-less-than-k/
// Difficulty: Hard

class Solution {
    public long countSubarrays(int[] nums, long k) {
        int j = 0;
        long ans = 0, curr = 0; //
        for(int i=0; i<nums.length; i++) { // i = 0, j = 0
            curr += nums[i]; // 11
            while(curr*(i-j+1) >= k) { // 11 * 1 >= 10
                curr -= nums[j]; // 0
                j++; // 1
            }
            ans += i-j+1;
        }
        return ans;
    }
}
