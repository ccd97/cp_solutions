// 33. Search in Rotated Sorted Array
// https://leetcode.com/problems/search-in-rotated-sorted-array/
// Difficulty: Medium

class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int lo = 0, hi = n-1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if(nums[mid] == target) {
                return mid;
            }
            if (nums[mid] > nums[hi]) {
                lo = mid + 1;
            }
            else {
                hi = mid;
            }
        }
        lo = nums[lo] > nums[hi] ? hi : lo;;
        hi = lo + n - 1;
        while(lo <= hi) {
            int mid = lo + (hi-lo)/2;
            if(nums[mid%n] == target) {
                return mid%n;
            }
            else if(nums[mid%n] < target) {
                lo = mid+1;
            }
            else {
                hi = mid-1;
            }
        }
        return -1;
    }
}
