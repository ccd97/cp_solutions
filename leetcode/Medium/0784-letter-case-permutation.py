# 784. Letter Case Permutation
# https://leetcode.com/problems/letter-case-permutation/
# Difficulty: Medium

class Solution:
    def letterCasePermutation(self, s: str) -> List[str]:
        result = set()

        def rec(s, pos):
            result.add(s)
            if pos >= len(s):
                return
            if not s[pos].isdigit() and s[pos].islower():
                rec(s[:pos] + s[pos].upper() + s[pos+1:], pos+1)
            if not s[pos].isdigit() and s[pos].isupper():
                rec(s[:pos] + s[pos].lower() + s[pos+1:], pos+1)
            rec(s, pos+1)

        rec(s, 0)

        return list(result)
