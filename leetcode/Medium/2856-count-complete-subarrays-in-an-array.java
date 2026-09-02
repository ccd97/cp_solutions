// 2856. Count Complete Subarrays in an Array
// https://leetcode.com/problems/count-complete-subarrays-in-an-array/
// Difficulty: Medium

class Solution {
    public int countCompleteSubarrays(int[] nums) {
        int ans = 0;
        int n = nums.length;
        int[] mp = new int[2001];
        Arrays.fill(mp, 0);
        int arrCnt = 0;
        for(int i=0; i<n; i++) {
            if(mp[nums[i]] == 0) arrCnt++;
            mp[nums[i]]++;
        }
        for(int i=0; i<n; i++) {
            Arrays.fill(mp, 0);
            int cnt = 0;
            for(int j=i; j<n; j++) {
                if(mp[nums[j]] == 0) cnt++;
                mp[nums[j]]++;
                if(arrCnt == cnt) ans++;
            }
        }
        return ans;
    }
}
