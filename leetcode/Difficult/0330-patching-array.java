// 330. Patching Array
// https://leetcode.com/problems/patching-array/
// Difficulty: Hard

class Solution {
    public int minPatches(int[] nums, int n) {
        long reach = 0;
        int i = 0, ans = 0;
        while(reach < n) {
            long req = reach + 1;
            if(i < nums.length && nums[i] <= req) {
                reach += nums[i];
                i++;
            }
            else {
                ans++;
                reach += req;
            }
        }
        return ans;
    }
}
