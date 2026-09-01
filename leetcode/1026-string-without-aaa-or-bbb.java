// 1026. String Without AAA or BBB
// https://leetcode.com/problems/string-without-aaa-or-bbb/
// Difficulty: Medium

class Solution {
    public String strWithout3a3b(int a, int b) {
        boolean useA = a > b;
        String ans = "";
        while(a > 0 || b > 0) {
            int ratio = 0;
            if(a != 0 && b != 0) ratio = Math.ceilDiv(useA ? a : b, useA ? b : a);
            if(useA) {
                if(a > 1 && ratio > 1) { ans += "aa"; a-=2; }
                else if(a > 0) { ans += "a"; a--; }
                useA = false;
            }
            else {
                if(b > 1 && ratio > 1) { ans += "bb"; b-=2; }
                else if(b > 0) { ans += "b"; b--; }
                useA = true;
            }
        }
        return ans;
    }
}
