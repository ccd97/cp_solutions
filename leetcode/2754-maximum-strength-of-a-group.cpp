// 2754. Maximum Strength of a Group
// https://leetcode.com/problems/maximum-strength-of-a-group/
// Difficulty: Medium

class Solution {
public:
    long long maxStrength(vector<int>& nums) {
        if(nums.size() == 1)
            return nums[0];
        int smn = -10, nc = 0, zc = 0;
        long long ans = 1;
        for(int i : nums) {
            if(i == 0) {
                zc++;
                continue;
            }
            ans *= i;
            if(i < 0) nc++;
            if(i < 0 && i > smn) smn = i;
        }
        if(nc % 2 == 1) {
            ans /= smn;
        }
        return (zc == nums.size() || (zc == nums.size()-1 && nc == 1)) ? 0 : ans;
    }
};
