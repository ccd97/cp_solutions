// 3141. Minimum Size Subarray in Infinite Array
// https://leetcode.com/problems/minimum-size-subarray-in-infinite-array/
// Difficulty: Medium

class Solution {
public:
    int minSizeSubarray(vector<int>& nums, int target) {
        int ans = 0;
        long long stn = 0;
        unordered_map<long long, int> mp;
        for(int i=0; i<nums.size(); i++) {
            stn += nums[i];
            mp[stn] = i;
        }
        ans = floor(target/stn) * nums.size();
        target %= stn;
        for(int i=0; i<nums.size(); i++) {
            stn += nums[i];
            mp[stn] = nums.size()+i;
        }
        if(target == 0) return ans;
        int pans = nums.size();
        for(auto me : mp) {
            auto it = mp.find(me.first + target);
            if(it != mp.end()) {
                pans = min(pans, it->second - me.second);
            }
        }
        if(pans == nums.size()) {
            return -1;
        }
        else {
            return ans + pans;
        }
    }
};
