// 4054. Count Distinct Integers After Removing Zeros
// https://leetcode.com/problems/count-distinct-integers-after-removing-zeros/
// Difficulty: Medium

class Solution {

    HashMap<String, Long> dp = new HashMap<>();

    public long digitDp(String s, int pos, boolean tight, boolean zero) {
        if(pos == s.length()) return zero ? 0 : 1;
        String dpKey = pos + "#" + (tight?0:1) + "#" + (zero?0:1);
        if(dp.containsKey(dpKey)) return dp.get(dpKey);
        long ans = 0;
        int till = tight ? s.charAt(pos)-'0' : 9;
        for(int i=0; i<=till; i++) {
            boolean newTight = tight && (i == till);
            if(i == 0 && zero) {
                ans += digitDp(s, pos + 1, newTight, true);
            } else if(i != 0) {
                ans += digitDp(s, pos + 1, newTight, false);
            }
        }
        dp.put(dpKey, ans);
        return ans;
    }

    public long countDistinct(long n) {
        String num = String.valueOf(n);
        return digitDp(num, 0, true, true);
    }
}
