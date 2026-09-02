// 1777. Determine if Two Strings Are Close
// https://leetcode.com/problems/determine-if-two-strings-are-close/
// Difficulty: Medium

class Solution {
    public boolean closeStrings(String word1, String word2) {
        int[] w1c = new int[26];
        int[] w2c = new int[26];
        for(char c : word1.toCharArray()) w1c[c-'a']++;
        for(char c : word2.toCharArray()) w2c[c-'a']++;
        for(int i=0; i<26; i++) if((w1c[i] == 0) ^ (w2c[i] == 0)) return false;
        Arrays.sort(w1c);
        Arrays.sort(w2c);
        for(int i=0; i<26; i++) if(w1c[i] != w2c[i]) return false;
        return true;
    }
}
