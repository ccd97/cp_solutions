// 1616. Minimum Difference Between Largest and Smallest Value in Three Moves
// https://leetcode.com/problems/minimum-difference-between-largest-and-smallest-value-in-three-moves/
// Difficulty: Medium

class Solution {
public:
    int minDifference(vector<int>& nums) {
        int sz = nums.size();
        if(nums.size() <= 4) return 0;
        sort(nums.begin(), nums.end());
        int ans = INT_MAX;
        for(int i=0; i<4; i++) {
            ans = min(ans, (nums[sz-i-1] - nums[3-i]));
        }
        return ans;
    }
};
