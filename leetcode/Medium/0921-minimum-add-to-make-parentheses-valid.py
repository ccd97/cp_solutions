# 921. Minimum Add to Make Parentheses Valid
# https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/
# Difficulty: Medium

class Solution:
    def minAddToMakeValid(self, s: str) -> int:
        result = 0
        curr = 0
        for c in s:
            if c ==')':
                curr -= 1
            else:
                curr += 1
            if curr < 0:
                result += 1
                curr += 1
        return result + curr
