# 1003. Check If Word Is Valid After Substitutions
# https://leetcode.com/problems/check-if-word-is-valid-after-substitutions/
# Difficulty: Medium

class Solution:
    def isValid(self, s: str) -> bool:
        stack = []
        
        for ch in s:
            stack.append(ch)

            while len(stack) >= 3 and stack[-3] == 'a' and stack[-2] == 'b' and stack[-1] == 'c':
                [stack.pop() for _ in range(3)]
        
        return len(stack) == 0
