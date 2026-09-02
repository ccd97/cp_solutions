// 719. Find K-th Smallest Pair Distance
// https://leetcode.com/problems/find-k-th-smallest-pair-distance/
// Difficulty: Hard

/*
 * @lc app=leetcode id=719 lang=java
 *
 * [719] Find K-th Smallest Pair Distance
 *
 * https://leetcode.com/problems/find-k-th-smallest-pair-distance/description/
 *
 * algorithms
 * Hard (46.29%)
 * Likes:    3960
 * Dislikes: 125
 * Total Accepted:    215.1K
 * Total Submissions: 461.7K
 * Testcase Example:  '[1,3,1]\n1'
 *
 * The distance of a pair of integers a and b is defined as the absolute
 * difference between a and b.
 *
 * Given an integer array nums and an integer k, return the k^th smallest
 * distance among all the pairs nums[i] and nums[j] where 0 <= i < j <
 * nums.length.
 *
 *
 * Example 1:
 *
 *
 * Input: nums = [1,3,1], k = 1
 * Output: 0
 * Explanation: Here are all the pairs:
 * (1,3) -> 2
 * (1,1) -> 0
 * (3,1) -> 2
 * Then the 1^st smallest distance pair is (1,1), and its distance is 0.
 *
 *
 * Example 2:
 *
 *
 * Input: nums = [1,1,1], k = 2
 * Output: 0
 *
 *
 * Example 3:
 *
 *
 * Input: nums = [1,6,1], k = 3
 * Output: 5
 *
 *
 *
 * Constraints:
 *
 *
 * n == nums.length
 * 2 <= n <= 10^4
 * 0 <= nums[i] <= 10^6
 * 1 <= k <= n * (n - 1) / 2
 *
 *
 */

// @lc code=start

import java.util.Arrays;

class Solution {

    public int calculate(int[] nums, int val) {
        int l = 0, r = 1, res = 0;
        for(; r<nums.length; r++) {
            while(nums[r] - nums[l] > val && l < r) {
                l++;
            }
            res += r-l;
        }

        return res;
    }

    public int smallestDistancePair(int[] nums, int k) {
        Arrays.sort(nums);
        int lo = 0, hi = nums[nums.length-1] - nums[0];
        int mid = lo;

        while(lo < hi) {
            mid = lo + (hi - lo) / 2;

            int calc = calculate(nums, mid);

            if(calc >= k) {
                hi = mid;
            }
            else {
                lo = mid + 1;
            }

        }

        return hi;

    }
}
// @lc code=end
