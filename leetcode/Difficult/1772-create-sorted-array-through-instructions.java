// 1772. Create Sorted Array through Instructions
// https://leetcode.com/problems/create-sorted-array-through-instructions/
// Difficulty: Hard

class Solution {

    int[] BIT = new int[100001];
    int MOD = 1000000007;

    void add(int i) {
        while(i < 100001) {
            BIT[i] = (BIT[i] + 1) % MOD;
            i += i & -i;
        }
    }

    int sum(int i) {
        int sm = 0;
        while(i > 0) {
            sm = (sm + BIT[i]) % MOD;
            i -= i & -i;
        }
        return sm;
    }

    public int createSortedArray(int[] instructions) {
        int n = instructions.length;
        long l,r,ans = 0;
        for(var i : instructions) {
            add(i);
            l = sum(i-1);
            r = sum(100000) - sum(i);
            ans = (ans + Math.min(l, r)) % MOD;
        }
        return (int)ans;
    }
}
