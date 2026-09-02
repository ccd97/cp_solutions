// 3810. Count Numbers with Non-Decreasing Digits
// https://leetcode.com/problems/count-numbers-with-non-decreasing-digits/
// Difficulty: Hard

class Solution {

    int MOD = 1000000007;

    Map<String, Integer> dp = new HashMap<>();

    public int digitDp(String num, int b, int pos, boolean tight, int last) {
        if(pos >= num.length()) {
            return 1;
        }

        String dpKey = pos + "," + tight + "," + last;
        if(dp.containsKey(dpKey)) return dp.get(dpKey);

        int res = 0;
        int limit = tight ? (num.charAt(pos) - '0') : (b-1);
        for(int i=last; i<=limit; i++) {
            boolean newTight = tight && (i==limit);
            res = (res + digitDp(num, b, pos+1, newTight, i)) % MOD;
        }

        dp.put(dpKey, res);
        return res;
    }

    int checkOneNum(String num) {
        for(int i=0; i<num.length()-1; i++) {
            if(num.charAt(i) > num.charAt(i+1)) return 0;
        }
        return 1;
    }

    String convertToBase(String num, int b) {
        StringBuilder result = new StringBuilder();
        StringBuilder current = new StringBuilder(num);

        while(current.length() > 0) {
            int remainder = 0;
            StringBuilder next = new StringBuilder();

            for(int i = 0; i < current.length(); i++) {
                int digit = remainder * 10 + (current.charAt(i) - '0');
                if(i > 0 || digit >= b) {
                    next.append(digit / b);
                }
                remainder = digit % b;
            }

            result.insert(0, (char)('0' + remainder));
            current = next;
        }

        return result.toString();
    }

    public int countNumbers(String l, String r, int b) {
        l = convertToBase(l, b);
        r = convertToBase(r, b);
        int num1C = digitDp(l, b, 0, true, 0);
        dp = new HashMap<>();
        int num2C = digitDp(r, b, 0, true, 0);
        return (num2C - num1C + checkOneNum(l) + MOD) % MOD;
    }
}
