// 35. Search Insert Position
// https://leetcode.com/problems/search-insert-position/
// Difficulty: Easy

class Solution {
    public int searchInsert(int[] nums, int target) {
        int lo = 0, hi = nums.length-1, mid, ans = nums.length;
        while(lo <= hi) {
            mid = lo + (hi-lo)/2;
            if(nums[mid] == target) return mid;
            else if(nums[mid] < target) {
                lo = mid+1;
            }
            else {
                hi = mid-1;
                ans = mid;
            }
        }
        return ans;
    }
}
