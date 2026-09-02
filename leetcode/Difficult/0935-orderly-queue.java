// 935. Orderly Queue
// https://leetcode.com/problems/orderly-queue/
// Difficulty: Hard

class Solution {
    public String orderlyQueue(String s, int k) {
        if(k==1) {
            String[] allS = new String[s.length()];
            for(int i=0; i<s.length(); i++) {
                allS[i] = s.substring(i, s.length()) + s.substring(0, i);
            }
            Arrays.sort(allS);
            return allS[0];
        }
        else {
            var ca = s.toCharArray();
            Arrays.sort(ca);
            return new String(ca);
        }
    }
}
