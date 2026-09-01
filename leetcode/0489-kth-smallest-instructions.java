// 489. Kth Smallest Instructions
// https://leetcode.com/problems/kth-smallest-instructions/
// Difficulty: Hard

import java.math.BigInteger;

class Solution {
    public String kthSmallestPath(int[] destination, int k) {
        BigInteger[] fact = new BigInteger[31];
        fact[0] = BigInteger.ONE;
        for(int i=1; i<31; i++) {
            fact[i] = fact[i-1].multiply(BigInteger.valueOf(i));
        }
        int h = destination[1], v = destination[0];
        String ans = "";
        for(;h > 0 && v > 0;) {
            // (h+v)!/(h!v!)
            long hWays = fact[h-1+v].divide(fact[h-1]).divide(fact[v]).longValue();
            if(k > hWays) {
                k -= hWays;
                ans += "V";
                v--;
            }
            else {
                ans += "H";
                h--;
            }
        }
        while(h>0) {
            ans += "H";
            h--;
        }
        while(v>0) {
            ans += "V";
            v--;
        }
        return ans;
    }
}
