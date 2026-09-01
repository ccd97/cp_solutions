// 3. Longest Substring Without Repeating Characters
// https://leetcode.com/problems/longest-substring-without-repeating-characters/
// Difficulty: Medium

class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> dupe = new HashSet();
        int p = 0, mxAns = 0;
        for(int i=0; i<s.length(); i++) {
            if(dupe.contains(s.charAt(i))) {
                mxAns = Math.max(mxAns, i-p);
                while(s.charAt(p) != s.charAt(i)) {
                    dupe.remove(s.charAt(p));
                    p++;
                }
                p++;
                mxAns = Math.max(mxAns, i-p+1);
            }
            else {
                dupe.add(s.charAt(i));
            }
        }
        mxAns = Math.max(mxAns, s.length()-p);
        return mxAns;
    }
}
