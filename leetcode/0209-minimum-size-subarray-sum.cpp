// 209. Minimum Size Subarray Sum
// https://leetcode.com/problems/minimum-size-subarray-sum/
// Difficulty: Medium

class Solution {
public:
    int minSubArrayLen(int x, vector<int>& nums) {
        int n = nums.size(), minlen = n+1, l = 0, r = 0;
        long long sm = 0;
        while (r < n)  {
            while (sm<x and r<n) {
                sm += nums[r]; r++;
            }
            while (sm>=x and l<n) {
                minlen = min(minlen, r-l);
                sm -= nums[l]; l++;
            }
        }
        return minlen==n+1?0:minlen;
    }
};
