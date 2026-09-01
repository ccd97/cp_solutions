// 2397. Count Number of Ways to Place Houses
// https://leetcode.com/problems/count-number-of-ways-to-place-houses/
// Difficulty: Medium

class Solution {

    public int MOD = 1000000007;

    public int countHousePlacements(int n) {
        int[] fib = new int[n+3];
        fib[1] = 2;
        fib[2] = 3;
        for(int i=3; i<n+1; i++) {
            fib[i] = (fib[i-1] + fib[i-2]) % MOD;
        }
        return (int)((1l * fib[n] * fib[n]) % MOD);
    }
}
