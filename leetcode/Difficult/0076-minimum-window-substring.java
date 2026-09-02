// 76. Minimum Window Substring
// https://leetcode.com/problems/minimum-window-substring/
// Difficulty: Hard

class Solution {

    boolean isValid(int[][] sc, int[][] tc) {
        for(int i=0; i<26; i++) {
            if(sc[i][0] < tc[i][0] || sc[i][1] < tc[i][1]) return false;
        }
        return true;
    }

    public String minWindow(String s, String t) {
        String ans = "";
        int m = s.length();
        int n = t.length();
        int lo = n, hi = m, mid;
        int[][] tc = new int[26][2];
        for(int i=0; i<n; i++) {
            if(Character.isLowerCase(t.charAt(i))) tc[t.charAt(i)-'a'][0]++;
            else tc[t.charAt(i)-'A'][1]++;

        }
        while(lo <= hi) {
            mid = lo + (hi-lo)/2;
            int[][] ac = new int[26][2];
            boolean found = false;
            for(int i=0; i<mid; i++) {
                if(Character.isLowerCase(s.charAt(i))) ac[s.charAt(i)-'a'][0]++;
                else ac[s.charAt(i)-'A'][1]++;
            }
            for(int i=mid;; i++) {
                if(isValid(ac,tc)) {
                    found = true;
                    ans = s.substring(i-mid, i);
                    break;
                }
                if(i==m) break;
                if(Character.isLowerCase(s.charAt(i))) ac[s.charAt(i)-'a'][0]++;
                else ac[s.charAt(i)-'A'][1]++;
                if(Character.isLowerCase(s.charAt(i-mid))) ac[s.charAt(i-mid)-'a'][0]--;
                else ac[s.charAt(i-mid)-'A'][1]--;
            }
            if(found) {
                hi = mid-1;
            }
            else {
                lo = mid+1;
            }
        }
        return ans;
    }
}
