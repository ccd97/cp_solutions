// 3759. Choose K Elements With Maximum Sum
// https://leetcode.com/problems/choose-k-elements-with-maximum-sum/
// Difficulty: Medium

/*
 * @lc app=leetcode id=3478 lang=java
 *
 * [3478] Choose K Elements With Maximum Sum
 *
 * https://leetcode.com/problems/choose-k-elements-with-maximum-sum/description/
 *
 * algorithms
 * Medium (33.11%)
 * Likes:    187
 * Dislikes: 9
 * Total Accepted:    20.8K
 * Total Submissions: 61.1K
 * Testcase Example:  '[4,2,1,5,3]\n[10,20,30,40,50]\n2'
 *
 * You are given two integer arrays, nums1 and nums2, both of length n, along
 * with a positive integer k.
 *
 * For each index i from 0 to n - 1, perform the following:
 *
 *
 * Find all indices j where nums1[j] is less than nums1[i].
 * Choose at most k values of nums2[j] at these indices to maximize the total
 * sum.
 *
 *
 * Return an array answer of size n, where answer[i] represents the result for
 * the corresponding index i.
 *
 *
 * Example 1:
 *
 *
 * Input: nums1 = [4,2,1,5,3], nums2 = [10,20,30,40,50], k = 2
 *
 * Output: [80,30,0,80,50]
 *
 * Explanation:
 *
 *
 * For i = 0: Select the 2 largest values from nums2 at indices [1, 2, 4] where
 * nums1[j] < nums1[0], resulting in 50 + 30 = 80.
 * For i = 1: Select the 2 largest values from nums2 at index [2] where
 * nums1[j] < nums1[1], resulting in 30.
 * For i = 2: No indices satisfy nums1[j] < nums1[2], resulting in 0.
 * For i = 3: Select the 2 largest values from nums2 at indices [0, 1, 2, 4]
 * where nums1[j] < nums1[3], resulting in 50 + 30 = 80.
 * For i = 4: Select the 2 largest values from nums2 at indices [1, 2] where
 * nums1[j] < nums1[4], resulting in 30 + 20 = 50.
 *
 *
 *
 * Example 2:
 *
 *
 * Input: nums1 = [2,2,2,2], nums2 = [3,1,2,3], k = 1
 *
 * Output: [0,0,0,0]
 *
 * Explanation:
 *
 * Since all elements in nums1 are equal, no indices satisfy the condition
 * nums1[j] < nums1[i] for any i, resulting in 0 for all positions.
 *
 *
 *
 * Constraints:
 *
 *
 * n == nums1.length == nums2.length
 * 1 <= n <= 10^5
 * 1 <= nums1[i], nums2[i] <= 10^6
 * 1 <= k <= n
 *
 *
 */

// @lc code=start

import java.util.Arrays;
import java.util.PriorityQueue;

class Solution {

    class Data {
        int idx;
        int num1;
        int num2;
        long result;

        Data(int idx, int num1, int num2) {
            this.num1 = num1;
            this.num2 = num2;
            this.idx = idx;
            this.result = 0;
        }
    }

    public long[] findMaxSum(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;
        Data[] data = new Data[n];
        for(int i=0; i<n; i++) {
            data[i] = new Data(i, nums1[i], nums2[i]);
        }

        Arrays.sort(data, (a,b) -> {
            if(a.num1 == b.num1) return a.idx - b.idx;
            else return a.num1 - b.num1;
        });

        PriorityQueue<Integer> queue = new PriorityQueue<>();
        long sum = 0;

        for(int i=0; i<n; i++) {
            if (i > 0 && data[i].num1 == data[i-1].num1) {
                data[i].result = data[i-1].result;
            } else {
                data[i].result = sum;
            }

            queue.add(data[i].num2);
            sum += data[i].num2;
            if(queue.size() > k) {
                sum -= queue.poll();
            }

        }

        long[] result = new long[n];
        for(int i=0; i<n; i++) {
            result[data[i].idx] = data[i].result;
        }
        return result;
    }
}
// @lc code=end
