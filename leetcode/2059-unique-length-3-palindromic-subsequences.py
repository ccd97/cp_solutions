# 2059. Unique Length-3 Palindromic Subsequences
# https://leetcode.com/problems/unique-length-3-palindromic-subsequences/
# Difficulty: Medium

class Solution:
    def countPalindromicSubsequence(self, s: str) -> int:
        mp = {}
        for idx, ch in enumerate(s):
            if ch in mp:
                mp[ch][1] = idx
            else:
                mp[ch] = [idx, -1]

        result = 0

        for k,v in mp.items():
            if v[1] != -1:
                st = set()
                for i in range(v[0]+1,v[1]):
                    st.add(s[i])
                result += len(st)

        return result
