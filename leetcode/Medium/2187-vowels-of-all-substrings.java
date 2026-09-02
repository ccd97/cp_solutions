// 2187. Vowels of All Substrings
// https://leetcode.com/problems/vowels-of-all-substrings/
// Difficulty: Medium

class Solution {
    public long countVowels(String word) {
        long ans = 0;
        int n = word.length();
        for(int i=0; i<n; i++) {
            var c = word.charAt(i);
            // 1
            // 2, 2
            // 3, 4, 3
            // 4, 6, 6, 4
            // 5, 8, 9, 8, 5
            // 6, 10, 12, 12, 10, 6
            // T(n,i) = (i+1)*(n-i)
            if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') ans += 1l*(i+1)*(n-i);
        }
        return ans;
    }
}
