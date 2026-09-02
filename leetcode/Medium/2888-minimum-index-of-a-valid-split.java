// 2888. Minimum Index of a Valid Split
// https://leetcode.com/problems/minimum-index-of-a-valid-split/
// Difficulty: Medium

/*
 * @lc app=leetcode id=2780 lang=java
 *
 * [2780] Minimum Index of a Valid Split
 */

// @lc code=start

import java.util.HashMap;

class Solution {
    public int minimumIndex(List<Integer> nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(var n: nums) {
            map.merge(n, 1, Integer::sum);
        }
        int n = nums.size(), mx = -1, cnt = 0, nos = 0;
        for(var e : map.entrySet()) {
            if(e.getValue() > cnt) {
                cnt = e.getValue();
                mx = e.getKey();
            }
        }
        for(int i=1; i<n; i++) {
            if(nums.get(i-1) == mx) nos++;
            if(nos > i/2 && (cnt-nos) > (n-i)/2) return i-1;
        }
        return -1;
    }
}
// @lc code=end
