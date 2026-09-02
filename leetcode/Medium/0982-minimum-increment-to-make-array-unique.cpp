// 982. Minimum Increment to Make Array Unique
// https://leetcode.com/problems/minimum-increment-to-make-array-unique/
// Difficulty: Medium

class Solution {
public:
    int minIncrementForUnique(vector<int>& nums) {
        sort(nums.begin(), nums.end());
        vector<int> exp;
        for(int i=0; i<nums.size(); i++) {
            if(i==0) {
                exp.push_back(nums[i]);
                continue;
            }
            if(nums[i] > exp.back()) {
                exp.push_back(nums[i]);
            }
            else if(nums[i] <= exp.back()) {
                exp.push_back(exp.back() + 1);
            }
        }
        int ans = 0;
        for(int i=0; i<nums.size(); i++) {
            ans += exp[i] - nums[i];
        }
        return ans;
    }
};
