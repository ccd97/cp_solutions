// 4090. Minimum String Length After Balanced Removals
// https://leetcode.com/problems/minimum-string-length-after-balanced-removals/
// Difficulty: Medium

class Solution {
    public int minLengthAfterRemovals(String s) {
        int a = 0, b = 0;
        for(char c : s.toCharArray()) {
            if(c == 'a') a++;
            if(c == 'b') b++;
        }
        return Math.abs(b-a);
    }
}
