// 233. Number of Digit One
// https://leetcode.com/problems/number-of-digit-one/
// Difficulty: Hard

class Solution {

    HashMap<String, Integer> dp = new HashMap<>();

    String num;

    public int digitDp(int pos, boolean tight, int ones) {
        String key = pos + "," + tight + "," + ones;
        if(pos >= num.length()) return ones;
        if(dp.containsKey(key)) return dp.get(key);
        int ans = 0;
        int numTill = tight ? num.charAt(pos)-'0' : 9;
        for(int i=0; i<=numTill; i++) {
            boolean newTight = tight && (i == num.charAt(pos)-'0');
            ans += digitDp(pos+1, newTight, ones + ((i==1)?1:0));
        }
        dp.put(key, ans);
        return ans;
    }

    public int countDigitOne(int n) {
        num = String.valueOf(n);
        return digitDp(0, true, 0);
    }
}
