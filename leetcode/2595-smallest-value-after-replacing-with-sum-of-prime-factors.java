// 2595. Smallest Value After Replacing With Sum of Prime Factors
// https://leetcode.com/problems/smallest-value-after-replacing-with-sum-of-prime-factors/
// Difficulty: Medium

/*
 * @lc app=leetcode id=2507 lang=java
 *
 * [2507] Smallest Value After Replacing With Sum of Prime Factors
 *
 * https://leetcode.com/problems/smallest-value-after-replacing-with-sum-of-prime-factors/description/
 *
 * algorithms
 * Medium (49.76%)
 * Likes:    463
 * Dislikes: 29
 * Total Accepted:    33.2K
 * Total Submissions: 66.4K
 * Testcase Example:  '15'
 *
 * You are given a positive integer n.
 *
 * Continuously replace n with the sum of its prime factors.
 *
 *
 * Note that if a prime factor divides n multiple times, it should be included
 * in the sum as many times as it divides n.
 *
 *
 * Return the smallest value n will take on.
 *
 *
 * Example 1:
 *
 *
 * Input: n = 15
 * Output: 5
 * Explanation: Initially, n = 15.
 * 15 = 3 * 5, so replace n with 3 + 5 = 8.
 * 8 = 2 * 2 * 2, so replace n with 2 + 2 + 2 = 6.
 * 6 = 2 * 3, so replace n with 2 + 3 = 5.
 * 5 is the smallest value n will take on.
 *
 *
 * Example 2:
 *
 *
 * Input: n = 3
 * Output: 3
 * Explanation: Initially, n = 3.
 * 3 is the smallest value n will take on.
 *
 *
 *
 * Constraints:
 *
 *
 * 2 <= n <= 10^5
 *
 *
 */

// @lc code=start

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

class Solution {

    HashMap<Integer, List<Integer>> primef = new HashMap<>();

    void runSieve() {
        boolean prime[] = new boolean[100005];
        Arrays.fill(prime, true);
        for(int i=2; i*i < 100005; i++) {
            if(!prime[i]) continue;
            for(int j=i*i; j < 100005; j+=i) {
                primef.computeIfAbsent(j, k -> new ArrayList<>()).add(i);
                prime[j] = false;
            }
        }
    }

    int primeSum(int n) {
        if(!primef.containsKey(n)) return n;
        for(var p : primef.get(n)) {
            if(n % p == 0) {
                return p + primeSum(n/p);
            }
        }
        return n;
    }

    public int smallestValue(int n) {
        runSieve();
        while(primef.containsKey(n)) {
            int ps = primeSum(n);
            if(ps == n) break;
            n = ps;
        }
        return n;
    }
}
// @lc code=end
