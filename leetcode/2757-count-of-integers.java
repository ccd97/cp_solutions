// 2757. Count of Integers
// https://leetcode.com/problems/count-of-integers/
// Difficulty: Hard

class Solution {

    int MOD = 1_000_000_007;

    int min_sum, max_sum;
    HashMap<String, Integer> dp = new HashMap<>();

    int digitDP(String num, int curr, boolean tight, int dsum) {
        if(dsum > max_sum) {
            return 0;
        }
        if(curr >= num.length()) {
            return dsum >= min_sum ? 1 : 0;
        }

        String dpKey = curr+","+tight+","+dsum;
        if(dp.containsKey(dpKey)) return dp.get(dpKey);
        int ans = 0;
        int limit = tight ? (num.charAt(curr) - '0') : 9;
        for(int i=0; i<=limit; i++) {
            boolean newTight = tight && (i==limit);
            ans = (ans + digitDP(num, curr+1, newTight, dsum+i)) % MOD;
        }
        dp.put(dpKey, ans);
        return ans;
    }

    int countGood(String s) {
        int dc = 0;
        for(var c : s.toCharArray()) dc+= (c-'0');
        return (dc >= min_sum && dc <= max_sum) ? 1 : 0;
    }

    public int count(String num1, String num2, int _min_sum, int _max_sum) {
        min_sum = _min_sum; max_sum = _max_sum;
        int num1C = digitDP(num1, 0, true, 0);
        dp = new HashMap<>();
        int num2C = digitDP(num2, 0, true, 0);
        return (num2C - num1C + countGood(num1) + MOD)%MOD;
    }
}
